package com.neusoft.community.service.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.community.service.entity.Complaint;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface ComplaintMapper extends BaseMapper<Complaint> {
    @Select("SELECT * FROM complaint WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<Complaint> selectByUserId(Long userId);
    @Select("SELECT * FROM complaint WHERE status = 0 ORDER BY create_time DESC")
    List<Complaint> selectPending();
}
