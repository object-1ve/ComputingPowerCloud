package com.cpc.backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("regions")
public class Region {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private String description;
}
