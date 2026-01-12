package com.easwar.helloworld.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("api/")
public class HelloController {

	@RequestMapping("hello")
	public String getHello()
	{
		return "Welcome to this world!";
	}
}
