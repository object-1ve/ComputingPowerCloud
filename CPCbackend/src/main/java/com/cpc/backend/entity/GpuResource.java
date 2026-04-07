package com.cpc.backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("gpu_resources")
public class GpuResource {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String vram;
    private String host;
    private Integer regionId;
    private String cpuInfo;
    private String ramInfo;
    private String systemDisk;
    private String dataDisk;
    private Integer totalGpu;
    private Integer availableGpu;
    private BigDecimal price;
    private String unit;
    private Integer status;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
