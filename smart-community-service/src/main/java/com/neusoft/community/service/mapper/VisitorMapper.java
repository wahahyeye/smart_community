package com.neusoft.community.service.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.community.service.entity.Visitor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface VisitorMapper extends BaseMapper<Visitor> {
    @Select("SELECT * FROM visitor ORDER BY id DESC")
    List<Visitor> selectAllVisitors();
    @Select("SELECT * FROM visitor WHERE related_user = #{relatedUser} ORDER BY id DESC")
    List<Visitor> selectByRelatedUser(Long relatedUser);
}
