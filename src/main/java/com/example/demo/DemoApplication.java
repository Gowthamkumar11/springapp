package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@RestController
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	// @GetMapping("path")
	// public String getMethodName(@RequestParam String param) {
	// return new String();
	// }
	@GetMapping("/")
	public String helloWorld() {
		return "Hello Gowtham..! Welcome to Spring Boot";
	}

}
