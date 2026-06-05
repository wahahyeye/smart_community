package com.neusoft.community.service.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.community.service.entity.RepairApplication;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface RepairApplicationMapper extends BaseMapper<RepairApplication> {
    @Select("SELECT * FROM repair_application WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<RepairApplication> selectByUserId(Long userId);
    @Select("SELECT * FROM repair_application WHERE status = 0 ORDER BY create_time DESC")
    List<RepairApplication> selectPending();
}
