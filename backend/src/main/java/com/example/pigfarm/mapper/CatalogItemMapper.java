package com.example.pigfarm.mapper;

import com.example.pigfarm.domain.CatalogItem;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface CatalogItemMapper {
    List<CatalogItem> list(@Param("keyword") String keyword, @Param("itemType") String itemType,
                           @Param("enabled") Boolean enabled, @Param("offset") int offset, @Param("size") int size);

    long count(@Param("keyword") String keyword, @Param("itemType") String itemType, @Param("enabled") Boolean enabled);

    CatalogItem findById(@Param("id") Long id);

    int insert(CatalogItem item);

    int update(CatalogItem item);

    int delete(@Param("id") Long id);
}
