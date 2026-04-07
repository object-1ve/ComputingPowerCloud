package com.cpc.backend.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cpc.backend.common.Result;
import com.cpc.backend.entity.GpuResource;
import com.cpc.backend.service.GpuResourceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "GPU资源管理")
@RestController
@RequestMapping("/api/gpu")
@RequiredArgsConstructor
public class GpuResourceController {
    private final GpuResourceService gpuResourceService;

    @Operation(summary = "获取GPU资源列表")
    @GetMapping("/list")
    public Result<List<GpuResource>> list(
            @RequestParam(required = false) Integer regionId,
            @RequestParam(required = false) String model,
            @RequestParam(required = false) Integer minAvailableGpu
    ) {
        LambdaQueryWrapper<GpuResource> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(regionId != null, GpuResource::getRegionId, regionId)
                    .like(StringUtils.hasText(model), GpuResource::getName, model)
                    .ge(minAvailableGpu != null, GpuResource::getAvailableGpu, minAvailableGpu)
                    .orderByDesc(GpuResource::getCreatedAt);
        
        return Result.success(gpuResourceService.list(queryWrapper));
    }

    @Operation(summary = "获取指定区域下的所有GPU型号")
    @GetMapping("/models")
    public Result<List<String>> getModelsByRegion(@RequestParam Integer regionId) {
        LambdaQueryWrapper<GpuResource> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(GpuResource::getName)
                    .eq(GpuResource::getRegionId, regionId)
                    .groupBy(GpuResource::getName);
        
        List<String> models = gpuResourceService.list(queryWrapper)
                .stream()
                .map(GpuResource::getName)
                .toList();
        return Result.success(models);
    }
}
