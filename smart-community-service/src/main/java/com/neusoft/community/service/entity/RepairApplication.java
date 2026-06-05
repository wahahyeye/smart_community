package com.neusoft.community.service.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("repair")
public class RepairApplication {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String repairType;
    private String title;
    private String description;
    private String imgUrl;
    private String phone;
    private String expectedTime;
    private Integer status;
    private String assignedWorker;
    private String handleDetail;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
