package com.example.herbshop.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.herbshop.entity.Herb;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface HerbMapper extends BaseMapper<Herb> {
}

