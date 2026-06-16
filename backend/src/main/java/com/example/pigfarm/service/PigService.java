package com.example.pigfarm.service;

import com.example.pigfarm.common.BusinessException;
import com.example.pigfarm.common.PageResult;
import com.example.pigfarm.common.PageUtils;
import com.example.pigfarm.domain.Pen;
import com.example.pigfarm.domain.Pig;
import com.example.pigfarm.mapper.PenMapper;
import com.example.pigfarm.mapper.PigMapper;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class PigService {
    private final PigMapper pigMapper;
    private final PenMapper penMapper;

    public PigService(PigMapper pigMapper, PenMapper penMapper) {
        this.pigMapper = pigMapper;
        this.penMapper = penMapper;
    }

    public PageResult<Pig> list(String earTag, Long batchId, Long penId, String status, Integer page, Integer size) {
        int p = PageUtils.normalizePage(page);
        int s = PageUtils.normalizeSize(size);
        return new PageResult<>(
                pigMapper.list(earTag, batchId, penId, status, PageUtils.offset(p, s), s),
                pigMapper.count(earTag, batchId, penId, status),
                p,
                s
        );
    }

    public Pig find(Long id) {
        Pig pig = pigMapper.findById(id);
        if (pig == null) {
            throw new BusinessException("生猪档案不存在");
        }
        return pig;
    }

    @Transactional
    public Pig create(Pig pig) {
        validateEarTag(pig);
        if (pigMapper.findByEarTag(pig.getEarTag()) != null) {
            throw new BusinessException(409, "耳标号已存在");
        }
        if (!StringUtils.hasText(pig.getStatus())) {
            pig.setStatus("在养");
        }
        if ("在养".equals(pig.getStatus())) {
            ensurePenCapacity(pig.getCurrentPenId());
        }
        pigMapper.insert(pig);
        if ("在养".equals(pig.getStatus())) {
            penMapper.increaseCount(pig.getCurrentPenId(), 1);
        }
        return pigMapper.findById(pig.getId());
    }

    @Transactional
    public Pig update(Long id, Pig pig) {
        Pig existing = find(id);
        validateEarTag(pig);
        Pig sameTag = pigMapper.findByEarTag(pig.getEarTag());
        if (sameTag != null && !Objects.equals(sameTag.getId(), id)) {
            throw new BusinessException(409, "耳标号已存在");
        }
        pig.setId(id);
        String oldStatus = existing.getStatus();
        String newStatus = StringUtils.hasText(pig.getStatus()) ? pig.getStatus() : oldStatus;
        pig.setStatus(newStatus);
        Long oldPen = existing.getCurrentPenId();
        Long newPen = pig.getCurrentPenId();
        if ("在养".equals(oldStatus) && !"在养".equals(newStatus)) {
            penMapper.decreaseCount(oldPen, 1);
        } else if (!"在养".equals(oldStatus) && "在养".equals(newStatus)) {
            ensurePenCapacity(newPen);
            penMapper.increaseCount(newPen, 1);
        } else if ("在养".equals(oldStatus) && "在养".equals(newStatus) && !Objects.equals(oldPen, newPen)) {
            ensurePenCapacity(newPen);
            penMapper.decreaseCount(oldPen, 1);
            penMapper.increaseCount(newPen, 1);
        }
        pigMapper.update(pig);
        return pigMapper.findById(id);
    }

    @Transactional
    public void delete(Long id) {
        Pig existing = find(id);
        pigMapper.delete(id);
        if ("在养".equals(existing.getStatus()) && existing.getCurrentPenId() != null) {
            penMapper.decreaseCount(existing.getCurrentPenId(), 1);
        }
    }

    private void validateEarTag(Pig pig) {
        if (pig == null || !StringUtils.hasText(pig.getEarTag())) {
            throw new BusinessException("耳标号不能为空");
        }
        if (pig.getCurrentPenId() == null) {
            throw new BusinessException("当前圈舍不能为空");
        }
    }

    private void ensurePenCapacity(Long penId) {
        Pen pen = penMapper.findByIdForUpdate(penId);
        if (pen == null) {
            throw new BusinessException("圈舍不存在");
        }
        if (!"NORMAL".equals(pen.getStatus())) {
            throw new BusinessException("圈舍状态不可用");
        }
        int current = pen.getCurrentCount() == null ? 0 : pen.getCurrentCount();
        int capacity = pen.getCapacity() == null ? 0 : pen.getCapacity();
        if (current + 1 > capacity) {
            throw new BusinessException("目标圈舍容量不足");
        }
    }
}
