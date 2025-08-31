package com.feiqi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.feiqi.entity.Cat;
import com.feiqi.entity.Master;
import com.feiqi.repository.CatRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class IndexController {
	@Autowired
	private CatRepository catRepository;

	@GetMapping("/HomeworkAction.do")
	public ModelAndView index(HttpSession session, @RequestParam(value = "keyword", required = false) String keyword) {
		ModelAndView mv = new ModelAndView("home");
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