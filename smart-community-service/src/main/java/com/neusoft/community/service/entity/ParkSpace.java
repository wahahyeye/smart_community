package com.neusoft.community.service.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("parking_space")
public class ParkSpace {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String spaceNumber;
    private String status;
    private Long ownerId;
    private String carNumber;
}
