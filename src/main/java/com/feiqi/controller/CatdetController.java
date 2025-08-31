package com.feiqi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.feiqi.entity.Cat;
import com.feiqi.repository.CatRepository;

@Controller
public class CatdetController {
	@Autowired
	private CatRepository catRepository;

	@GetMapping("/cat/{id}")
	public String catDetail(@PathVariable("id") Long id, Model model) {
		Cat cat = catRepository.findById(id).orElse(null);
		model.addAttribute("cat", cat);
		return "catdet";
	}
}
