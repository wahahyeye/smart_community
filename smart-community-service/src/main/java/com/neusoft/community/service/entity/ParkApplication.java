package com.neusoft.community.service.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("parking_application")
public class ParkApplication {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String spaceNumber;
    private String carNumber;
    private String status;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime applyTime;
}
