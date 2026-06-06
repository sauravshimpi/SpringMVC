package com.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HelloController {
	
	@RequestMapping("/")
	public String sayHello()
	{
		return "Login";
		
	}
	
	
	@RequestMapping("/test")
	public String gettest(Model m)
	{
		
		m.addAttribute("m3","this is via m3");
	
		return "testmodel";	
	}
	
	
	@GetMapping("/hello")
	public ModelAndView getmessage()
	{
		String msg ="Hello from GetMessage";
		return new ModelAndView("greet","message",msg);
	}
}
	
	
	
	
	
	
	


