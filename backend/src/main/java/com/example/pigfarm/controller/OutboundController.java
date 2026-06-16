package com.example.pigfarm.controller;

import com.example.pigfarm.auth.RequireRole;
import com.example.pigfarm.common.ApiResponse;
import com.example.pigfarm.common.PageResult;
import com.example.pigfarm.common.PageUtils;
import com.example.pigfarm.domain.OutboundRecord;
import com.example.pigfarm.mapper.OutboundMapper;
import com.example.pigfarm.service.OutboundService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/outbounds")
public class OutboundController {
    private final OutboundMapper outboundMapper;
    private final OutboundService outboundService;

    public OutboundController(OutboundMapper outboundMapper, OutboundService outboundService) {
        this.outboundMapper = outboundMapper;
        this.outboundService = outboundService;
    }

    @GetMapping
    public ApiResponse<PageResult<OutboundRecord>> list(@RequestParam(required = false) String earTag,
                                                        @RequestParam(required = false) String outboundType,
                                                        @RequestParam(required = false) Integer page,
                                                        @RequestParam(required = false) Integer size) {
        int p = PageUtils.normalizePage(page);
        int s = PageUtils.normalizeSize(size);
        return ApiResponse.ok(new PageResult<>(
                outboundMapper.list(earTag, outboundType, PageUtils.offset(p, s), s),
                outboundMapper.count(earTag, outboundType),
                p,
                s
        ));
    }

    @PostMapping
    @RequireRole({"ADMIN", "BREEDING_MANAGER"})
    public ApiResponse<OutboundRecord> create(@RequestBody OutboundRecord record) {
        return ApiResponse.ok(outboundService.create(record));
    }

    @DeleteMapping("/{id}")
    @RequireRole({"ADMIN"})
    public ApiResponse<Void> delete(@PathVariable Long id) {
        outboundMapper.delete(id);
        return ApiResponse.ok();
    }
}
