package com.feiqi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.feiqi.entity.Cat;
import com.feiqi.entity.Master;
import com.feiqi.repository.CatRepository;
import com.feiqi.repository.MasterRepository;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class LoginController {
	@Autowired
	private MasterRepository masterRepository;
	@Autowired
	private CatRepository catRepository;
	// 登录页面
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
	// 登录验证
	@PostMapping("/login.do")
	public ModelAndView login(@ModelAttribute Master user, HttpSession session) {
		ModelAndView mv = new ModelAndView();
		mv.addObject("user", user);
		Master dbUser = masterRepository.findByUsername(user.getUsername());
		if (dbUser != null && dbUser.getUserpwd().equals(user.getUserpwd())) {
			session.setAttribute("user", dbUser);
			mv.setViewName("redirect:/Home");
		} else {
			mv.addObject("errMsg", "您输入的昵称或密码不正确！");
			mv.setViewName("login");
		}
		return mv;
	}
	// 注册页面
	@PostMapping("/register")
	public ModelAndView register(@Valid @ModelAttribute("master") Master master, BindingResult result, Model model,
			HttpSession session) {
		ModelAndView mv = new ModelAndView("login");
		mv.addObject("master", master);
		// 通过控制showSignUp切换注册和登录表单
		mv.addObject("showSignUp", true);
		if (result.hasErrors()) {
			mv.addObject("usernameError", "");
			return mv;
		}
		Master dbuser = masterRepository.findByUsername(master.getUsername());
		if (dbuser != null) {
			mv.addObject("usernameError", "用户名已存在");
			return mv;
		}
		masterRepository.save(master);
		session.setAttribute("user", master);
		mv.addObject("success", "注册成功！");
		mv.setViewName("redirect:/Home");
		return mv;
	}
	// 主页
	@GetMapping("/Home")
	public ModelAndView index(HttpSession session, @RequestParam(value = "keyword", required = false) String keyword) {
		ModelAndView mv = new ModelAndView("Home");
		mv.addObject("user", (Master) session.getAttribute("user"));
		List<Cat> list;
		if (keyword != null && !keyword.trim().isEmpty()) {
			list = catRepository.searchCats(keyword.trim());
		} else {
			list = catRepository.findAll();
		}
		mv.addObject("cats", list);
		mv.addObject("keyword", keyword);
		return mv;
	}
}