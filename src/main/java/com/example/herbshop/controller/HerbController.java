package com.example.herbshop.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.herbshop.entity.Herb;
import com.example.herbshop.service.HerbService;
import com.example.herbshop.vo.HerbVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/herb")
public class HerbController {

    @Resource
    private HerbService herbService;

    /**
     * 可选条件：herbName、status，不传就忽略该条件
     */
    @ResponseBody
    @GetMapping("/search")
    public List<HerbVO> searchHerb(
            @RequestParam(required = false) String herbName,
            @RequestParam(required = false) String status
    ) {
        LambdaQueryWrapper<Herb> wrapper = new LambdaQueryWrapper<>();
        if (herbName != null && !herbName.isBlank()) {
            wrapper.like(Herb::getHerbName, herbName);
        }
        if (status != null && !status.isBlank()) {
            wrapper.eq(Herb::getStatus, status);
        }
        List<Herb> herbList = herbService.list(wrapper);

        List<HerbVO> voList = herbList.stream().map(herb -> {
            HerbVO vo = new HerbVO();
            vo.setId(herb.getId());
            vo.setHerbName(herb.getHerbName());
            vo.setPrice(herb.getPrice());
            vo.setStock(herb.getStock());
            vo.setDescription(herb.getDescription());
            vo.setStatus(herb.getStatus());
            return vo;
        }).collect(Collectors.toList());
        return voList;
    }

    // 中药列表页
    @GetMapping("/list")
    public String herbList(Model model) {
        List<Herb> herbList = herbService.list();
        model.addAttribute("herbList", herbList);
        return "herbList";
    }

    // 中药详情页，传id
    @GetMapping("/detail")
    public String herbDetail(@RequestParam("id") Integer id, Model model) {
        Herb herb = herbService.getById(id);
        model.addAttribute("herb", herb);
        return "herbDetail";
    }
}