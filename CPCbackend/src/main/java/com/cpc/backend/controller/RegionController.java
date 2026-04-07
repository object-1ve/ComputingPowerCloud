package com.cpc.backend.controller;

import com.cpc.backend.common.Result;
import com.cpc.backend.entity.Region;
import com.cpc.backend.service.RegionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "区域管理")
@RestController
@RequestMapping("/api/regions")
@RequiredArgsConstructor
@lombok.extern.slf4j.Slf4j
public class RegionController {
    private final RegionService regionService;

    @Operation(summary = "获取所有区域列表")
    @GetMapping("/list")
    public Result<List<Region>> list() {
        log.info("正在获取区域列表...");
        return Result.success(regionService.list());
    }
}
