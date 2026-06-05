package com.neusoft.community.service.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.community.service.entity.PropertyPayment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface PropertyPaymentMapper extends BaseMapper<PropertyPayment> {
    @Select("SELECT * FROM property_payment WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<PropertyPayment> selectByUserId(Long userId);

    @Select("SELECT COALESCE(SUM(amount), 0) FROM property_payment WHERE user_id = #{userId} AND status = 1 AND fee_config_id = #{feeConfigId}")
    BigDecimal sumPaidAmountByUserAndConfig(@Param("userId") Long userId, @Param("feeConfigId") Long feeConfigId);
}
