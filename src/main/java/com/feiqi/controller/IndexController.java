package com.feiqi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.feiqi.entity.Master;

import jakarta.servlet.http.HttpSession;

@Controller
public class IndexController {
    @RequestMapping(value = "/HomeworkAction.do", method = RequestMethod.GET)
    public  ModelAndView index(HttpSession session) {
        ModelAndView mv = new ModelAndView("home");
        mv.addObject("user",(Master) session.getAttribute("user"));
        return mv;
    }
}
