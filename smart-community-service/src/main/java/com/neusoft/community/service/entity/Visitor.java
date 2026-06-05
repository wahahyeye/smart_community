package com.neusoft.community.service.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("visitor")
public class Visitor {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String visitorType;
    private String purpose;
    private String visitTime;
    private Long relatedUser;
    private Integer status;
}
