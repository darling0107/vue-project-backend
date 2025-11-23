package com.example.controller;

import com.example.service.MailService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class RegisterController {

    @Resource
    MailService mailService;

    @PostMapping("/code")
    public String getCode(@RequestParam String email, HttpSession session){
        Random random = new Random();
        String verifyCode = random.nextInt(900000) + 100000 + "";
        System.out.println(email);
        session.getAttribute("verifyCode");
        mailService.sendMail(
                "2387496530@qq.com",
                email,
                "2387496530@qq.com",
                "验证码",
                "你的验证码是: " + verifyCode
        );
        return "获取验证码成功";
    }
}
