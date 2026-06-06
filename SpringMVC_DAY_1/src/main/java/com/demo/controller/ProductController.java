package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.demo.Service.ProductService;
import com.demo.beans.Product;

@Controller
@RequestMapping("/product")
public class ProductController {

	@Autowired
	ProductService pservice;
	
	
	@GetMapping("/viewProducts")
	public ModelAndView  getAllProducts() {
		
		
		List<Product> plist = pservice.getAllProduct();
		System.out.println(plist.size());
		return new ModelAndView("displayall","plist",plist);
		
		
		
	}
	
}
