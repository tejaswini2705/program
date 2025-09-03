package com.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProgramController {
	
	@GetMapping(value="/hello")
	public String getHello()
	{
		return "Helloteju";
	}
	
	@GetMapping(value="/add")
	public int getAdd()
	{
		return 6+7;
	}

}
