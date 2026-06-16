package com.example.pigfarm.controller;

import com.example.pigfarm.auth.RequireRole;
import com.example.pigfarm.common.ApiResponse;
import com.example.pigfarm.common.PageResult;
import com.example.pigfarm.domain.Pig;
import com.example.pigfarm.service.PigService;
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
@RequestMapping("/api/pigs")
public class PigController {
    private final PigService pigService;

    public PigController(PigService pigService) {
        this.pigService = pigService;
    }

    @GetMapping
    public ApiResponse<PageResult<Pig>> list(@RequestParam(required = false) String earTag,
                                             @RequestParam(required = false) Long batchId,
                                             @RequestParam(required = false) Long penId,
                                             @RequestParam(required = false) String status,
                                             @RequestParam(required = false) Integer page,
                                             @RequestParam(required = false) Integer size) {
        return ApiResponse.ok(pigService.list(earTag, batchId, penId, status, page, size));
    }

    @GetMapping("/{id}")
    public ApiResponse<Pig> detail(@PathVariable Long id) {
        return ApiResponse.ok(pigService.find(id));
    }

    @PostMapping
    @RequireRole({"ADMIN", "BREEDING_MANAGER"})
    public ApiResponse<Pig> create(@RequestBody Pig pig) {
        return ApiResponse.ok(pigService.create(pig));
    }

    @PutMapping("/{id}")
    @RequireRole({"ADMIN", "BREEDING_MANAGER"})
    public ApiResponse<Pig> update(@PathVariable Long id, @RequestBody Pig pig) {
        return ApiResponse.ok(pigService.update(id, pig));
    }

    @DeleteMapping("/{id}")
    @RequireRole({"ADMIN"})
    public ApiResponse<Void> delete(@PathVariable Long id) {
        pigService.delete(id);
        return ApiResponse.ok();
    }
}
