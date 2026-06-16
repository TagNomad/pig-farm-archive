package com.example.pigfarm.service;

import com.example.pigfarm.common.BusinessException;
import com.example.pigfarm.domain.OutboundRecord;
import com.example.pigfarm.domain.Pig;
import com.example.pigfarm.mapper.OutboundMapper;
import com.example.pigfarm.mapper.PenMapper;
import com.example.pigfarm.mapper.PigMapper;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OutboundService {
    private final OutboundMapper outboundMapper;
    private final PigMapper pigMapper;
    private final PenMapper penMapper;

    public OutboundService(OutboundMapper outboundMapper, PigMapper pigMapper, PenMapper penMapper) {
        this.outboundMapper = outboundMapper;
        this.pigMapper = pigMapper;
        this.penMapper = penMapper;
    }

    @Transactional
    public OutboundRecord create(OutboundRecord record) {
        if (record == null || record.getPigId() == null) {
            throw new BusinessException("请选择出栏生猪");
        }
        Pig pig = pigMapper.findById(record.getPigId());
        if (pig == null) {
            throw new BusinessException("生猪档案不存在");
        }
        if (!"在养".equals(pig.getStatus())) {
            throw new BusinessException("只有在养生猪可以出栏");
        }
        if (outboundMapper.findByPigId(record.getPigId()) != null) {
            throw new BusinessException("该生猪已有出栏记录");
        }
        BigDecimal weight = record.getWeight() == null ? BigDecimal.ZERO : record.getWeight();
        BigDecimal price = record.getSalePrice() == null ? BigDecimal.ZERO : record.getSalePrice();
        record.setIncome(weight.multiply(price));
        outboundMapper.insert(record);
        pigMapper.updateStatus(record.getPigId(), "已出栏");
        if (pig.getCurrentPenId() != null) {
            penMapper.decreaseCount(pig.getCurrentPenId(), 1);
        }
        return record;
    }
}
