package com.feiqi.controller;

import ch.qos.logback.core.model.Model;
import com.feiqi.entity.Master;
import org.apache.catalina.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

@Controller
public class LoginController {
    /*@RequestMapping(value = "/login.do", method = {RequestMethod.GET})
    public String login1(){
        return "login";
    }*/

    @RequestMapping(value = "/login.do", method = {RequestMethod.GET})
    public ModelAndView index() {
        ModelAndView mv = new ModelAndView("login");
        Master user = new Master();
        user.setUsername("damin");
        user.setUserpwd("1234");
        mv.addObject("user",user);
        return mv;
    }

    @RequestMapping(value = "/login.do", method = RequestMethod.POST)
    public ModelAndView login(@ModelAttribute Master user) {
        ModelAndView mv = new ModelAndView();
        mv.addObject("user",user);
        if(user.getUsername().equals("admin") && user.getUserpwd().equals("1234")){
            mv.setViewName("redirect:/HomeworkAction.do");
        } else {
            mv.addObject("errMsg", "您输入的昵称或密码不正确！");
            mv.setViewName("login");
        }
        return mv;
    }
}
