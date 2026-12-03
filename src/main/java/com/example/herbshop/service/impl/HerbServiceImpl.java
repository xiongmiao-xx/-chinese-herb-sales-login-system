package com.example.herbshop.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.example.herbshop.entity.Herb;
import com.example.herbshop.mapper.HerbMapper;
import com.example.herbshop.service.HerbService;
import org.springframework.stereotype.Service;

@Service
public class HerbServiceImpl extends ServiceImpl<HerbMapper, Herb> implements HerbService {
}
