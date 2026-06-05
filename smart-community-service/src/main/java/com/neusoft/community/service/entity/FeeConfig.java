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
    @TableField("fee_name")
    private String feeName;
    @TableField("unit_price")
    private BigDecimal unitPrice;
    private String unit;
    private Integer status;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
