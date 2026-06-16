package com.example.pigfarm.service;

import com.example.pigfarm.common.BusinessException;
import com.example.pigfarm.domain.Pen;
import com.example.pigfarm.domain.Pig;
import com.example.pigfarm.domain.TransferEvent;
import com.example.pigfarm.mapper.PenMapper;
import com.example.pigfarm.mapper.PigMapper;
import com.example.pigfarm.mapper.TransferEventMapper;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransferService {
    private final PigMapper pigMapper;
    private final PenMapper penMapper;
    private final TransferEventMapper transferEventMapper;

    public TransferService(PigMapper pigMapper, PenMapper penMapper, TransferEventMapper transferEventMapper) {
        this.pigMapper = pigMapper;
        this.penMapper = penMapper;
        this.transferEventMapper = transferEventMapper;
    }

    @Transactional
    public TransferEvent transfer(TransferEvent event) {
        if (event == null || event.getPigId() == null || event.getTargetPenId() == null) {
            throw new BusinessException("请选择生猪和目标圈舍");
        }
        Pig pig = pigMapper.findById(event.getPigId());
        if (pig == null) {
            throw new BusinessException("生猪档案不存在");
        }
        if (!"在养".equals(pig.getStatus())) {
            throw new BusinessException("只有在养生猪可以转群");
        }
        Long sourcePenId = pig.getCurrentPenId();
        if (Objects.equals(sourcePenId, event.getTargetPenId())) {
            throw new BusinessException("目标圈舍不能与当前圈舍相同");
        }
        Pen sourcePen = penMapper.findByIdForUpdate(sourcePenId);
        Pen targetPen = penMapper.findByIdForUpdate(event.getTargetPenId());
        if (sourcePen == null || targetPen == null) {
            throw new BusinessException("圈舍不存在");
        }
        int targetCurrent = targetPen.getCurrentCount() == null ? 0 : targetPen.getCurrentCount();
        int targetCapacity = targetPen.getCapacity() == null ? 0 : targetPen.getCapacity();
        if (!"NORMAL".equals(targetPen.getStatus()) || targetCurrent + 1 > targetCapacity) {
            throw new BusinessException("目标圈舍不可用或容量不足");
        }
        event.setSourcePenId(sourcePenId);
        transferEventMapper.insert(event);
        penMapper.decreaseCount(sourcePenId, 1);
        penMapper.increaseCount(event.getTargetPenId(), 1);
        pigMapper.updatePen(event.getPigId(), event.getTargetPenId());
        return event;
    }
}
