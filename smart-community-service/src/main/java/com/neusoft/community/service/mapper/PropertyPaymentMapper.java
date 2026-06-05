package com.neusoft.community.service.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.community.service.entity.PropertyPayment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface PropertyPaymentMapper extends BaseMapper<PropertyPayment> {
    @Select("SELECT * FROM property_payment WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<PropertyPayment> selectByUserId(Long userId);
}
