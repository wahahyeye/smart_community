package com.neusoft.community.service.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("complaint")
public class Complaint {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String content;
    private Integer isHandled;
    private String handleResult;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
