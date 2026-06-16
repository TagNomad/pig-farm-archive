package com.example.pigfarm.service;

import com.example.pigfarm.common.BusinessException;
import com.example.pigfarm.domain.ImmunizationEvent;
import com.example.pigfarm.domain.OtherEvent;
import com.example.pigfarm.mapper.ImmunizationEventMapper;
import com.example.pigfarm.mapper.OtherEventMapper;
import com.example.pigfarm.mapper.PigMapper;
import org.springframework.stereotype.Service;

@Service
public class EventService {
    private final PigMapper pigMapper;
    private final ImmunizationEventMapper immunizationEventMapper;
    private final OtherEventMapper otherEventMapper;

    public EventService(PigMapper pigMapper, ImmunizationEventMapper immunizationEventMapper, OtherEventMapper otherEventMapper) {
        this.pigMapper = pigMapper;
        this.immunizationEventMapper = immunizationEventMapper;
        this.otherEventMapper = otherEventMapper;
    }

    public ImmunizationEvent createImmunization(ImmunizationEvent event) {
        if (event == null || event.getPigId() == null || pigMapper.findById(event.getPigId()) == null) {
            throw new BusinessException("请选择有效生猪");
        }
        immunizationEventMapper.insert(event);
        return event;
    }

    public OtherEvent createOther(OtherEvent event) {
        if (event == null || event.getPigId() == null || pigMapper.findById(event.getPigId()) == null) {
            throw new BusinessException("请选择有效生猪");
        }
        otherEventMapper.insert(event);
        return event;
    }
}
