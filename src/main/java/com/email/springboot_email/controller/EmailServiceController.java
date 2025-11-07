package com.email.springboot_email.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.email.springboot_email.model.EmailEntity;
import com.email.springboot_email.service.IEmailService;

@RestController
@RequestMapping("/email-service")
public class EmailServiceController {

	
	@Autowired
	private IEmailService emailService ;
	
	@PostMapping("/send")
	public ResponseEntity<String> sendEmail(@RequestBody EmailEntity emailEntity) {
		emailService.setEmail(emailEntity);
		
		return ResponseEntity.ok("Email sent successfully!!!");
	}
}
