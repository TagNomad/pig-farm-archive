package com.example.pigfarm.controller;

import com.example.pigfarm.auth.RequireRole;
import com.example.pigfarm.common.ApiResponse;
import com.example.pigfarm.common.PageResult;
import com.example.pigfarm.common.PageUtils;
import com.example.pigfarm.domain.ImmunizationEvent;
import com.example.pigfarm.domain.OtherEvent;
import com.example.pigfarm.domain.TransferEvent;
import com.example.pigfarm.mapper.ImmunizationEventMapper;
import com.example.pigfarm.mapper.OtherEventMapper;
import com.example.pigfarm.mapper.TransferEventMapper;
import com.example.pigfarm.service.EventService;
import com.example.pigfarm.service.TransferService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final ImmunizationEventMapper immunizationEventMapper;
    private final TransferEventMapper transferEventMapper;
    private final OtherEventMapper otherEventMapper;
    private final EventService eventService;
    private final TransferService transferService;

    public EventController(ImmunizationEventMapper immunizationEventMapper,
                           TransferEventMapper transferEventMapper,
                           OtherEventMapper otherEventMapper,
                           EventService eventService,
                           TransferService transferService) {
        this.immunizationEventMapper = immunizationEventMapper;
        this.transferEventMapper = transferEventMapper;
        this.otherEventMapper = otherEventMapper;
        this.eventService = eventService;
        this.transferService = transferService;
    }

    @GetMapping("/immunizations")
    public ApiResponse<PageResult<ImmunizationEvent>> immunizations(@RequestParam(required = false) Long pigId,
                                                                    @RequestParam(required = false) String earTag,
                                                                    @RequestParam(required = false) Integer page,
                                                                    @RequestParam(required = false) Integer size) {
        int p = PageUtils.normalizePage(page);
        int s = PageUtils.normalizeSize(size);
        return ApiResponse.ok(new PageResult<>(
                immunizationEventMapper.list(pigId, earTag, PageUtils.offset(p, s), s),
                immunizationEventMapper.count(pigId, earTag),
                p,
                s
        ));
    }

    @PostMapping("/immunizations")
    @RequireRole({"ADMIN", "BREEDING_MANAGER", "FEEDER"})
    public ApiResponse<ImmunizationEvent> createImmunization(@RequestBody ImmunizationEvent event) {
        return ApiResponse.ok(eventService.createImmunization(event));
    }

    @DeleteMapping("/immunizations/{id}")
    @RequireRole({"ADMIN"})
    public ApiResponse<Void> deleteImmunization(@PathVariable Long id) {
        immunizationEventMapper.delete(id);
        return ApiResponse.ok();
    }

    @GetMapping("/transfers")
    public ApiResponse<PageResult<TransferEvent>> transfers(@RequestParam(required = false) Long pigId,
                                                            @RequestParam(required = false) String earTag,
                                                            @RequestParam(required = false) Integer page,
                                                            @RequestParam(required = false) Integer size) {
        int p = PageUtils.normalizePage(page);
        int s = PageUtils.normalizeSize(size);
        return ApiResponse.ok(new PageResult<>(
                transferEventMapper.list(pigId, earTag, PageUtils.offset(p, s), s),
                transferEventMapper.count(pigId, earTag),
                p,
                s
        ));
    }

    @PostMapping("/transfers")
    @RequireRole({"ADMIN", "BREEDING_MANAGER", "FEEDER"})
    public ApiResponse<TransferEvent> createTransfer(@RequestBody TransferEvent event) {
        return ApiResponse.ok(transferService.transfer(event));
    }

    @DeleteMapping("/transfers/{id}")
    @RequireRole({"ADMIN"})
    public ApiResponse<Void> deleteTransfer(@PathVariable Long id) {
        transferEventMapper.delete(id);
        return ApiResponse.ok();
    }

    @GetMapping("/others")
    public ApiResponse<PageResult<OtherEvent>> others(@RequestParam(required = false) Long pigId,
                                                      @RequestParam(required = false) String earTag,
                                                      @RequestParam(required = false) String eventType,
                                                      @RequestParam(required = false) Integer page,
                                                      @RequestParam(required = false) Integer size) {
        int p = PageUtils.normalizePage(page);
        int s = PageUtils.normalizeSize(size);
        return ApiResponse.ok(new PageResult<>(
                otherEventMapper.list(pigId, earTag, eventType, PageUtils.offset(p, s), s),
                otherEventMapper.count(pigId, earTag, eventType),
                p,
                s
        ));
    }

    @PostMapping("/others")
    @RequireRole({"ADMIN", "BREEDING_MANAGER", "FEEDER"})
    public ApiResponse<OtherEvent> createOther(@RequestBody OtherEvent event) {
        return ApiResponse.ok(eventService.createOther(event));
    }

    @DeleteMapping("/others/{id}")
    @RequireRole({"ADMIN"})
    public ApiResponse<Void> deleteOther(@PathVariable Long id) {
        otherEventMapper.delete(id);
        return ApiResponse.ok();
    }
}
