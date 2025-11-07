package com.email.springboot_email.service;

import java.io.File;
import java.lang.System.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.email.springboot_email.model.EmailEntity;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements IEmailService{

	@Autowired
	private JavaMailSender javaMailSender;
	
	
	@Override
	public void setEmail(EmailEntity emailEntity) {
		
		MimeMessage mimeMessage = javaMailSender.createMimeMessage();
		
		try {
			
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage , true);
			
			helper.setCc(emailEntity.getCcEmail());
			helper.setTo(emailEntity.getToEmail());
			helper.setSubject(emailEntity.getSubject());
			helper.setText(emailEntity.getBody());
			
			FileSystemResource resource = new FileSystemResource(new File(emailEntity.getAttachment()));
			
			helper.addAttachment(resource.getFilename(), resource);
			
			javaMailSender.send(mimeMessage);
			
			System.out.println("Email sent successfully!!!");
			
		} catch (MessagingException e) {

			e.printStackTrace();
		}
		
		
	}
}
