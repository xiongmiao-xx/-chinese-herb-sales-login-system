package com.example.herbshop.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.herbshop.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
