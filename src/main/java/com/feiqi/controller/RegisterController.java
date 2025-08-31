package com.feiqi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.feiqi.entity.Master;
import com.feiqi.repository.MasterRepository;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class RegisterController {
	@Autowired
	private MasterRepository masterRepository;

	@GetMapping("/register")
	public String showRegisterForm(Model model) {
		model.addAttribute("master", new Master());
		return "register";
	}

	@PostMapping("/register")
	public ModelAndView register(@Valid @ModelAttribute("master") Master master, BindingResult result, Model model,
			HttpSession session) {
		ModelAndView mv = new ModelAndView("login");
		mv.addObject("master", master);
		// 通过控制showSignUp切换注册和登录表单
		mv.addObject("showSignUp", true);
		if (result.hasErrors()) {
			mv.addObject("usernameError");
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
		mv.setViewName("redirect:/HomeworkAction.do");
		return mv;
	}
}