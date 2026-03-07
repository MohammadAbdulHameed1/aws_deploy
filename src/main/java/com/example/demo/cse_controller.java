package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class cse_controller {
	@GetMapping("/home")
	public String disk() {
		return "This is from 23MH1A05N3";
	}
	@GetMapping("/cse")
	public String disk2() {
		return "Welcome to aws";
	}
}
