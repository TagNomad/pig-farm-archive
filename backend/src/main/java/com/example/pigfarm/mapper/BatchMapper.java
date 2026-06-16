package com.example.pigfarm.mapper;

import com.example.pigfarm.domain.PigBatch;
import java.time.LocalDate;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface BatchMapper {
    List<PigBatch> list(@Param("batchNo") String batchNo, @Param("breed") String breed, @Param("penId") Long penId,
                        @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate,
                        @Param("offset") int offset, @Param("size") int size);

    long count(@Param("batchNo") String batchNo, @Param("breed") String breed, @Param("penId") Long penId,
               @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    PigBatch findById(@Param("id") Long id);

    int insert(PigBatch batch);

    int update(PigBatch batch);

    int delete(@Param("id") Long id);
}
