package com.feiqi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.feiqi.entity.Cat;
import com.feiqi.entity.Master;
import com.feiqi.repository.CatRepository;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class CatController {
	@Autowired
	private CatRepository catRepository;

	// 查询当前用户已发布
	@GetMapping("/listcat")
	public ModelAndView listCat(HttpSession session) {
		Master user = (Master) session.getAttribute("user");
		List<Cat> cats = catRepository.findByUsername(user.getUsername());
		ModelAndView mv = new ModelAndView("listcat");
		mv.addObject("cats", cats);
		return mv;
	}

	// 删除猫猫
	@PostMapping("/deletecat/{id}")
	public String deleteCat(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		catRepository.deleteById(id);
		redirectAttributes.addFlashAttribute("msg", "删除成功");
		return "redirect:/listcat";
	}

	// 跳转到添加/编辑猫猫页面
	@GetMapping("/addcat")
	public ModelAndView addCatPage(@RequestParam(value = "id", required = false) Long id, HttpSession session) {
		ModelAndView mv = new ModelAndView("addcat");
		Cat cat;
		if (id != null) {
			cat = catRepository.findById(id).orElse(new Cat());
		} else {
			cat = new Cat();
		}
		mv.addObject("cat", cat);
		Master user = (Master) session.getAttribute("user");
		mv.addObject("user", user);
		return mv;
	}

	// 提交添加/编辑猫猫
	@PostMapping("/addcat")
	public ModelAndView addOrEditCat(@Valid Cat cat, BindingResult result, HttpSession session) {
		Master user = (Master) session.getAttribute("user");
		ModelAndView mv = new ModelAndView();
		if (result.hasErrors()) {
			mv.setViewName("addcat");
			mv.addObject("cat", cat);
			mv.addObject("org.springframework.validation.BindingResult.cat", result);
			mv.addObject("user", user);
			return mv;
		}
		 cat.setUsername(user.getUsername());
		catRepository.save(cat);
		mv.setViewName("redirect:/listcat");
		return mv;
	}
	// 查看猫猫详情
	@GetMapping("/cat/{id}")
	public String catDetail(@PathVariable("id") Long id, Model model) {
		Cat cat = catRepository.findById(id).orElse(null);
		model.addAttribute("cat", cat);
		return "catdet";
	}

}