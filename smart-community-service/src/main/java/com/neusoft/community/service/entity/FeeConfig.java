package com.neusoft.community.service.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("fee_config")
public class FeeConfig {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String feeType;
    private String name;
    private BigDecimal amount;
    private String unit;
    private String description;
    private Integer status;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
