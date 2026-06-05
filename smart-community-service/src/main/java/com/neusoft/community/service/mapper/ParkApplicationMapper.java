package com.neusoft.community.service.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.community.service.entity.ParkApplication;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface ParkApplicationMapper extends BaseMapper<ParkApplication> {
    @Select("SELECT * FROM parking_application WHERE user_id = #{userId} ORDER BY apply_time DESC")
    List<ParkApplication> selectByUserId(Long userId);
    @Select("SELECT * FROM parking_application WHERE status = 0 ORDER BY apply_time DESC")
    List<ParkApplication> selectPending();
}
