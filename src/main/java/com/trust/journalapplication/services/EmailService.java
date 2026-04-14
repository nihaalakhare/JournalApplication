package com.trust.journalapplication.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String mail;

    public void sendEmail(String to, String subject, String body) {
        try{

            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
//            message.setFrom(mail);
            mailSender.send(message);
            System.out.println("Email sent to: " + to);
        }catch(Exception e){
            log.error("Exception:  "+e.getMessage());
        }



    }
}
