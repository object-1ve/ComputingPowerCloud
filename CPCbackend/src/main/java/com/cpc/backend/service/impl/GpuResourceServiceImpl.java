package com.cpc.backend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cpc.backend.entity.GpuResource;
import com.cpc.backend.mapper.GpuResourceMapper;
import com.cpc.backend.service.GpuResourceService;
import org.springframework.stereotype.Service;

@Service
public class GpuResourceServiceImpl extends ServiceImpl<GpuResourceMapper, GpuResource> implements GpuResourceService {
}
