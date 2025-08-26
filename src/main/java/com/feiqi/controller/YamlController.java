package com.feiqi.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class YamlController {
    @Value("${Pages[0]}")
    private String page1;

    @Value("${Pages[1]}")
    private String page2;

    @Value("${Pages[2]}")
    private String page3;

    @RequestMapping( value = "/yml1.do", method = RequestMethod.GET )
    @ResponseBody
    public String yml1(){
        String msg = String.format("Pages[0]:%s,Pages[1]:%s,Pages[2]:%s",page1,page2,page3);
        return "<h1>"+msg+"<h1>";
    }
}
