package com.librarymanagement.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class MailUtils {
	
	@Autowired
	private JavaMailSender javaMail;

	
	public void sendEmail(String email, String subject, String text) {
		SimpleMailMessage mail=new SimpleMailMessage();
		mail.setTo(email);
		mail.setSubject(subject);
		mail.setText(text);
		
		javaMail.send(mail);
		
	}
}
