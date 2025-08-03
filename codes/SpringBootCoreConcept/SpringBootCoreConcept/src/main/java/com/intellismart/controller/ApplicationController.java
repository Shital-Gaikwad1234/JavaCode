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
		return ResponseEntity.ok("Hello...");
	}
	
	@GetMapping("/profile")
	public ResponseEntity<String> getProfile(){
		return ResponseEntity.ok("Java Developer");
	}
	
	@GetMapping("/service")
	public ResponseEntity<String> getService(){
		return ResponseEntity.ok("Smart Metering");
	}
	
}
