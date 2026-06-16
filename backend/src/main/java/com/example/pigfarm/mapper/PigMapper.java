package com.example.pigfarm.mapper;

import com.example.pigfarm.domain.Pig;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface PigMapper {
    List<Pig> list(@Param("earTag") String earTag, @Param("batchId") Long batchId,
                   @Param("penId") Long penId, @Param("status") String status,
                   @Param("offset") int offset, @Param("size") int size);

    long count(@Param("earTag") String earTag, @Param("batchId") Long batchId,
               @Param("penId") Long penId, @Param("status") String status);

    Pig findById(@Param("id") Long id);

    Pig findByEarTag(@Param("earTag") String earTag);

    int insert(Pig pig);

    int update(Pig pig);

    int updatePen(@Param("id") Long id, @Param("penId") Long penId);

    int updateStatus(@Param("id") Long id, @Param("status") String status);

    int delete(@Param("id") Long id);
}
