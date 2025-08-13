package com.demo1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class CodepushdemoApplication {

	@GetMapping("/")
	public String hello(){
		return "pushing code to github for first time";
	}

	public static void main(String[] args) {
		SpringApplication.run(CodepushdemoApplication.class, args);
	}

}
