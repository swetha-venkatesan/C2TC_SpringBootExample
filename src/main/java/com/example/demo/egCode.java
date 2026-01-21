package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class egCode {
	@GetMapping("/hello")
	public String hello() {
		return "hello spring boat";
	}
	@GetMapping("/status")
	public String status() {
		return "hello spring boat is running successfully";
	}
	

}
