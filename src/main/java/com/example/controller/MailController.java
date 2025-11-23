package com.example.controller;

import jakarta.annotation.Resource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;

@Controller
public class MailController {
    @Resource
    JavaMailSender javaMailSender;

    public void sendMail(String from, String to, String cc, String subject, String text){
        SimpleMailMessage smm = new SimpleMailMessage();
        smm.setFrom(from);
        smm.setTo(to);
        smm.setCc(cc);
        smm.setSubject(subject);
        smm.setText(text);
        javaMailSender.send(smm);
    }
}
