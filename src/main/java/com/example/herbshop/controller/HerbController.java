package com.example.herbshop.controller;



import com.example.herbshop.entity.Herb;
import com.example.herbshop.service.HerbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/herb")
public class HerbController {

    @Autowired
    private HerbService herbService;

    // 中药列表页
    @GetMapping("/list")
    public String herbList(Model model){
        List<Herb> herbList = herbService.list();
        model.addAttribute("herbList", herbList);
        return "herbList";
    }

    // 中药详情页，传id
    @GetMapping("/detail")
    public String herbDetail(@RequestParam("id") Integer id, Model model){
        Herb herb = herbService.getById(id);
        model.addAttribute("herb", herb);
        return "herbDetail";
    }
}