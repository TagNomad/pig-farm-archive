package com.example.pigfarm.mapper;

import com.example.pigfarm.domain.OtherEvent;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface OtherEventMapper {
    List<OtherEvent> list(@Param("pigId") Long pigId, @Param("earTag") String earTag, @Param("eventType") String eventType,
                          @Param("offset") int offset, @Param("size") int size);

    long count(@Param("pigId") Long pigId, @Param("earTag") String earTag, @Param("eventType") String eventType);

    int insert(OtherEvent event);

    int delete(@Param("id") Long id);
}
