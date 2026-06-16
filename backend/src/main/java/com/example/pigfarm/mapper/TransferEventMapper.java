package com.example.pigfarm.mapper;

import com.example.pigfarm.domain.TransferEvent;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface TransferEventMapper {
    List<TransferEvent> list(@Param("pigId") Long pigId, @Param("earTag") String earTag,
                             @Param("offset") int offset, @Param("size") int size);

    long count(@Param("pigId") Long pigId, @Param("earTag") String earTag);

    int insert(TransferEvent event);

    int delete(@Param("id") Long id);
}
