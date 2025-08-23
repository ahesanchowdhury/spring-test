package com.xworkz.student.service;

import com.xworkz.config.EmailConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Component;

@Component
public class EmailSenderImpl implements EmailSender {

  @Autowired
  EmailConfig configuration;

  @Override
  public void mailSend(String email, String otp) {
    System.out.println("Invoking mailSend ");
    SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
    simpleMailMessage.setTo(email);
    simpleMailMessage.setFrom("ahesanchowdhury2016@gmail.com");
    simpleMailMessage.setSubject("Otp to login");
    simpleMailMessage.setText("Otp for login " + otp);
    configuration.javaMailSender().send(simpleMailMessage);

    System.out.println("Otp sent for :" + email + " : " + otp);
  }
}
