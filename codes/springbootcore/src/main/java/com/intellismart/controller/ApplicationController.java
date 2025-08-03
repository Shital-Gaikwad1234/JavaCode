package com.intellismart.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApplicationController {

	@GetMapping
	public ResponseEntity<String> sayHello(){
		return ResponseEntity.ok("Hello...Everyone");
	}
	
	@GetMapping("/sayService")
	public ResponseEntity<String> sayService(){
		
		return ResponseEntity.ok("Welcome to India");
	}
	
}
