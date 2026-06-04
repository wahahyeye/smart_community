package com.neusoft.community.service.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.community.service.entity.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface NoticeMapper extends BaseMapper<Notice> {
    @Select("SELECT * FROM notice WHERE status = 1 ORDER BY sort ASC, create_time DESC")
    List<Notice> selectPublished();
}

@Mapper interface ParkSpaceMapper extends BaseMapper<ParkSpace> {
    @Select("SELECT * FROM park_space WHERE status = 0")
    List<ParkSpace> selectAvailable();
}

@Mapper
interface ParkApplicationMapper extends BaseMapper<ParkApplication> {
    @Select("SELECT * FROM park_application WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<ParkApplication> selectByUserId(Long userId);
    @Select("SELECT * FROM park_application WHERE status = 0 ORDER BY create_time DESC")
    List<ParkApplication> selectPending();
}

@Mapper
interface RepairApplicationMapper extends BaseMapper<RepairApplication> {
    @Select("SELECT * FROM repair_application WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<RepairApplication> selectByUserId(Long userId);
    @Select("SELECT * FROM repair_application WHERE status = 0 ORDER BY create_time DESC")
    List<RepairApplication> selectPending();
}

@Mapper
interface ComplaintMapper extends BaseMapper<Complaint> {
    @Select("SELECT * FROM complaint WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<Complaint> selectByUserId(Long userId);
    @Select("SELECT * FROM complaint WHERE status = 0 ORDER BY create_time DESC")
    List<Complaint> selectPending();
}

@Mapper
interface FeeConfigMapper extends BaseMapper<FeeConfig> {
    @Select("SELECT * FROM fee_config WHERE status = 1")
    List<FeeConfig> selectActive();
}

@Mapper
interface PropertyPaymentMapper extends BaseMapper<PropertyPayment> {
    @Select("SELECT * FROM property_payment WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<PropertyPayment> selectByUserId(Long userId);
}

@Mapper
interface VisitorMapper extends BaseMapper<Visitor> {
    @Select("SELECT * FROM visitor ORDER BY create_time DESC")
    List<Visitor> selectAllVisitors();
    @Select("SELECT * FROM visitor WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<Visitor> selectByUserId(Long userId);
}
