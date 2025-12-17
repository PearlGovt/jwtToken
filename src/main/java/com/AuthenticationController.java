package com;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthenticationController {

	@PostMapping(value = "/login")
	public String login(@RequestParam String userName) {
		return JwtUtil.generateToken(userName);
	}

	@GetMapping(value = "/validate")
	public String validate(@RequestParam String userName, @RequestParam String token) {
		
		 String tokenUserName = JwtUtil.extractUsername(token);
		
		 return (userName.equals(tokenUserName) ? "Valid Token" : "Invalid Token");
	}

}
