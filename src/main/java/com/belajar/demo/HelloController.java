package com.belajar.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@GetMapping("/hello")
	public String hello() {
		return "Hello springboot";
	}

	@GetMapping("/user")
	public UserDto getUser() {
		UserDto userDto = new UserDto();
		userDto.setName("Dwi Nuryadi");
		userDto.setEmail("[EMAIL_ADDRESS]");
		return userDto;
	}
}