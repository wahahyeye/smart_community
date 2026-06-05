package com.neusoft.community.service.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.community.service.entity.ParkSpace;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface ParkSpaceMapper extends BaseMapper<ParkSpace> {
    @Select("SELECT * FROM parking_space WHERE status = '0'")
    List<ParkSpace> selectAvailable();
}
