package com.neusoft.community.user.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户扩展信息实体
 */
@Data
@TableName("user_profile")
public class UserProfile {
    @TableId(type = IdType.INPUT)
    private Long userId;
    private String realName;
    private String avatar;
    private String gender;
    private String idCard;
    private String address;
    private String buildingInfo;
    private String emergencyContact;
    private String emergencyPhone;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
