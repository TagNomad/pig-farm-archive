package com.example.pigfarm.controller;

import com.example.pigfarm.auth.RequireRole;
import com.example.pigfarm.common.ApiResponse;
import com.example.pigfarm.common.PageResult;
import com.example.pigfarm.common.PageUtils;
import com.example.pigfarm.domain.CatalogItem;
import com.example.pigfarm.mapper.CatalogItemMapper;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/items")
public class CatalogItemController {
    private final CatalogItemMapper catalogItemMapper;

    public CatalogItemController(CatalogItemMapper catalogItemMapper) {
        this.catalogItemMapper = catalogItemMapper;
    }

    @GetMapping
    public ApiResponse<PageResult<CatalogItem>> list(@RequestParam(required = false) String keyword,
                                                     @RequestParam(required = false) String itemType,
                                                     @RequestParam(required = false) Boolean enabled,
                                                     @RequestParam(required = false) Integer page,
                                                     @RequestParam(required = false) Integer size) {
        int p = PageUtils.normalizePage(page);
        int s = PageUtils.normalizeSize(size);
        return ApiResponse.ok(new PageResult<>(
                catalogItemMapper.list(keyword, itemType, enabled, PageUtils.offset(p, s), s),
                catalogItemMapper.count(keyword, itemType, enabled),
                p,
                s
        ));
    }

    @GetMapping("/{id}")
    public ApiResponse<CatalogItem> detail(@PathVariable Long id) {
        return ApiResponse.ok(catalogItemMapper.findById(id));
    }

    @PostMapping
    @RequireRole({"ADMIN"})
    public ApiResponse<CatalogItem> create(@RequestBody CatalogItem item) {
        catalogItemMapper.insert(item);
        return ApiResponse.ok(catalogItemMapper.findById(item.getId()));
    }

    @PutMapping("/{id}")
    @RequireRole({"ADMIN"})
    public ApiResponse<CatalogItem> update(@PathVariable Long id, @RequestBody CatalogItem item) {
        item.setId(id);
        catalogItemMapper.update(item);
        return ApiResponse.ok(catalogItemMapper.findById(id));
    }

    @DeleteMapping("/{id}")
    @RequireRole({"ADMIN"})
    public ApiResponse<Void> delete(@PathVariable Long id) {
        catalogItemMapper.delete(id);
        return ApiResponse.ok();
    }
}
