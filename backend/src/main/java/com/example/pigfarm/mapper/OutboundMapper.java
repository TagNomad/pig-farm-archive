package com.example.pigfarm.mapper;

import com.example.pigfarm.domain.OutboundRecord;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface OutboundMapper {
    List<OutboundRecord> list(@Param("earTag") String earTag, @Param("outboundType") String outboundType,
                              @Param("offset") int offset, @Param("size") int size);

    long count(@Param("earTag") String earTag, @Param("outboundType") String outboundType);

    OutboundRecord findByPigId(@Param("pigId") Long pigId);

    int insert(OutboundRecord record);

    int delete(@Param("id") Long id);
}
