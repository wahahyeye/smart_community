package com.neusoft.community.service.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("property_payment")
public class PropertyPayment {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long feeConfigId;
    private BigDecimal amount;
    private Integer status;
    private String payMethod;
    private String note;
    private String payTime;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
