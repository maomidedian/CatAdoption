package com.feiqi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.feiqi.entity.Master;
import com.feiqi.repository.MasterRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	@Autowired
	private MasterRepository masterRepository;
	/*
	 * @RequestMapping(value = "/login.do", method = {RequestMethod.GET}) public
	 * String login1(){ return "login"; }
	 */

	@GetMapping("/login.do")
	public ModelAndView index(HttpSession session) {
		ModelAndView mv = new ModelAndView("login");
		Master user = new Master();
		user.setUsername("admin");
		user.setUserpwd("1234");
		session.setAttribute("user", user);
		mv.addObject("user", user);
		mv.addObject("master", new Master());
		return mv;
	}

	@PostMapping("/login.do")
	public ModelAndView login(@ModelAttribute Master user, HttpSession session) {
		ModelAndView mv = new ModelAndView();
		mv.addObject("user", user);
		Master dbUser = masterRepository.findByUsername(user.getUsername());
		if (dbUser != null && dbUser.getUserpwd().equals(user.getUserpwd())) {
			session.setAttribute("user", dbUser);
			mv.setViewName("redirect:/HomeworkAction.do");
		} else {
			mv.addObject("errMsg", "您输入的昵称或密码不正确！");
			mv.setViewName("login");
		}
		return mv;
	}
}