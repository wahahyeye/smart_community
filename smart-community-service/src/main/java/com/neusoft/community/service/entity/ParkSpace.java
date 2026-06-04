package com.neusoft.community.service.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("park_space")
public class ParkSpace {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String spaceNo;
    private String location;
    private String type;
    private Integer status;
    private String remark;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
