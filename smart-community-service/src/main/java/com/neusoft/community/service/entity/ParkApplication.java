package com.neusoft.community.service.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("park_application")
public class ParkApplication {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long parkSpaceId;
    private String plateNumber;
    private String applicantName;
    private String applicantPhone;
    private Integer status;
    private String reason;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
