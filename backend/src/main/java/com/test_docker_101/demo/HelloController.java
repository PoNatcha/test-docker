package com.test_docker_101.demo;

import javax.annotation.processing.Generated;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class HelloController {

	@GetMapping("/")
	public String hello() {
		return "Hello World from backend eiei";
	}
	@GetMapping("/test")
	public String test() {
		return "Hello World from backend test";	
	}

}
