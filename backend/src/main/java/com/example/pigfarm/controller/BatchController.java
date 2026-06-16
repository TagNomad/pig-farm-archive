package com.example.pigfarm.controller;

import com.example.pigfarm.auth.RequireRole;
import com.example.pigfarm.common.ApiResponse;
import com.example.pigfarm.common.PageResult;
import com.example.pigfarm.common.PageUtils;
import com.example.pigfarm.domain.PigBatch;
import com.example.pigfarm.mapper.BatchMapper;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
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
@RequestMapping("/api/batches")
public class BatchController {
    private final BatchMapper batchMapper;

    public BatchController(BatchMapper batchMapper) {
        this.batchMapper = batchMapper;
    }

    @GetMapping
    public ApiResponse<PageResult<PigBatch>> list(@RequestParam(required = false) String batchNo,
                                                  @RequestParam(required = false) String breed,
                                                  @RequestParam(required = false) Long penId,
                                                  @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                  @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                                                  @RequestParam(required = false) Integer page,
                                                  @RequestParam(required = false) Integer size) {
        int p = PageUtils.normalizePage(page);
        int s = PageUtils.normalizeSize(size);
        return ApiResponse.ok(new PageResult<>(
                batchMapper.list(batchNo, breed, penId, startDate, endDate, PageUtils.offset(p, s), s),
                batchMapper.count(batchNo, breed, penId, startDate, endDate),
                p,
                s
        ));
    }

    @GetMapping("/{id}")
    public ApiResponse<PigBatch> detail(@PathVariable Long id) {
        return ApiResponse.ok(batchMapper.findById(id));
    }

    @PostMapping
    @RequireRole({"ADMIN", "BREEDING_MANAGER"})
    public ApiResponse<PigBatch> create(@RequestBody PigBatch batch) {
        batchMapper.insert(batch);
        return ApiResponse.ok(batchMapper.findById(batch.getId()));
    }

    @PutMapping("/{id}")
    @RequireRole({"ADMIN", "BREEDING_MANAGER"})
    public ApiResponse<PigBatch> update(@PathVariable Long id, @RequestBody PigBatch batch) {
        batch.setId(id);
        batchMapper.update(batch);
        return ApiResponse.ok(batchMapper.findById(id));
    }

    @DeleteMapping("/{id}")
    @RequireRole({"ADMIN"})
    public ApiResponse<Void> delete(@PathVariable Long id) {
        batchMapper.delete(id);
        return ApiResponse.ok();
    }
}
