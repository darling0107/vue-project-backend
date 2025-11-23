package com.example.controller;

import com.alibaba.fastjson2.JSONObject;
import com.example.entity.Account;
import com.example.entity.User;
import com.example.service.UserService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Slf4j
@Controller
public class HelloController {

    @Resource
    UserService userService;

    @PostConstruct
    public void init(){
        log.info("init");
    }

    @GetMapping("/user")
    @ResponseBody
    public List<User> getUser(){
        Logger logger = LoggerFactory.getLogger("test");
        logger.info("用户查询了用户信息");
        return userService.findUser();
    }

    @PostMapping("/delete")
    @ResponseBody
    public String deleteUser(@RequestBody int id){
        System.out.println(id);
        userService.deleteUser(id);
        return "OK";
    }

    @PostMapping("/update")
    @ResponseBody
    public JSONObject updateUser(@RequestBody User newUser){
        JSONObject object = new JSONObject();
        userService.updateUser(newUser.getSid(), newUser.getName(), newUser.getSex());
        object.put("message", "更新用户成功");
        return object;
    }

    @PostMapping("/add")
    @ResponseBody
    public JSONObject addUser(@RequestBody User newUser){
        JSONObject object = new JSONObject();
        System.out.println(newUser);
        userService.addUser(newUser.getSid(), newUser.getName(), newUser.getSex());
        object.put("message", "success");
        return object;
    }

    @PostMapping("/login")
    @ResponseBody
    public JSONObject Login(@RequestBody User newUser){
        JSONObject object = new JSONObject();
        System.out.println(newUser);
        return object;
    }

    @PostMapping("/register")
    @ResponseBody
    public JSONObject Register(@RequestBody Account newAccount){
        JSONObject object = new JSONObject();
        System.out.println(newAccount);
        return object;
    }
}
