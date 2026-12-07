package com.raman.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	private final JavaMailSender javaMailSender;

	public EmailService(JavaMailSender javaMailSender) {
		super();
		this.javaMailSender = javaMailSender;
	}

	public void sendForgotPasswordMail(String to, String token) {

		String subject = "Password Reset Request";
		String resetLink = "http://localhost:8080/api/users/reset-password?token=" + token;
		String msg = "Hi,\n\nTo reset your password, click the link below:\n" + resetLink
				+ "\n\nIf you didn't request this, ignore this email.";

		SimpleMailMessage email = new SimpleMailMessage();
		email.setTo(to);
		email.setFrom("ramanjaneyareddyyerva@gmail.com");
		email.setSubject(subject);
		email.setText(msg);

		javaMailSender.send(email);
	}

}
