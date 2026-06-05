package com.neusoft.community.service.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.community.service.entity.FeeConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface FeeConfigMapper extends BaseMapper<FeeConfig> {
    @Select("SELECT * FROM fee_config WHERE status = 1")
    List<FeeConfig> selectActive();
}
