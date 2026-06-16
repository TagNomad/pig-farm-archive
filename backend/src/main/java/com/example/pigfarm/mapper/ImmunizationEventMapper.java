package com.example.pigfarm.mapper;

import com.example.pigfarm.domain.ImmunizationEvent;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface ImmunizationEventMapper {
    List<ImmunizationEvent> list(@Param("pigId") Long pigId, @Param("earTag") String earTag,
                                 @Param("offset") int offset, @Param("size") int size);

    long count(@Param("pigId") Long pigId, @Param("earTag") String earTag);

    int insert(ImmunizationEvent event);

    int delete(@Param("id") Long id);
}
