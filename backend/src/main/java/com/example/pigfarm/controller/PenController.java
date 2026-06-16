package com.example.pigfarm.controller;

import com.example.pigfarm.auth.RequireRole;
import com.example.pigfarm.common.ApiResponse;
import com.example.pigfarm.common.PageResult;
import com.example.pigfarm.common.PageUtils;
import com.example.pigfarm.domain.Pen;
import com.example.pigfarm.mapper.PenMapper;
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
@RequestMapping("/api/pens")
public class PenController {
    private final PenMapper penMapper;

    public PenController(PenMapper penMapper) {
        this.penMapper = penMapper;
    }

    @GetMapping
    public ApiResponse<PageResult<Pen>> list(@RequestParam(required = false) String keyword,
                                             @RequestParam(required = false) String type,
                                             @RequestParam(required = false) String status,
                                             @RequestParam(required = false) Integer page,
                                             @RequestParam(required = false) Integer size) {
        int p = PageUtils.normalizePage(page);
        int s = PageUtils.normalizeSize(size);
        return ApiResponse.ok(new PageResult<>(
                penMapper.list(keyword, type, status, PageUtils.offset(p, s), s),
                penMapper.count(keyword, type, status),
                p,
                s
        ));
    }

    @GetMapping("/{id}")
    public ApiResponse<Pen> detail(@PathVariable Long id) {
        return ApiResponse.ok(penMapper.findById(id));
    }

    @PostMapping
    @RequireRole({"ADMIN", "BREEDING_MANAGER"})
    public ApiResponse<Pen> create(@RequestBody Pen pen) {
        penMapper.insert(pen);
        return ApiResponse.ok(penMapper.findById(pen.getId()));
    }

    @PutMapping("/{id}")
    @RequireRole({"ADMIN", "BREEDING_MANAGER"})
    public ApiResponse<Pen> update(@PathVariable Long id, @RequestBody Pen pen) {
        pen.setId(id);
        penMapper.update(pen);
        return ApiResponse.ok(penMapper.findById(id));
    }

    @DeleteMapping("/{id}")
    @RequireRole({"ADMIN"})
    public ApiResponse<Void> delete(@PathVariable Long id) {
        penMapper.delete(id);
        return ApiResponse.ok();
    }
}
