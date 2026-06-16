package com.example.pigfarm.mapper;

import com.example.pigfarm.domain.Pen;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface PenMapper {
    List<Pen> list(@Param("keyword") String keyword, @Param("type") String type, @Param("status") String status,
                   @Param("offset") int offset, @Param("size") int size);

    long count(@Param("keyword") String keyword, @Param("type") String type, @Param("status") String status);

    Pen findById(@Param("id") Long id);

    Pen findByIdForUpdate(@Param("id") Long id);

    int insert(Pen pen);

    int update(Pen pen);

    int delete(@Param("id") Long id);

    int increaseCount(@Param("id") Long id, @Param("delta") int delta);

    int decreaseCount(@Param("id") Long id, @Param("delta") int delta);
}
