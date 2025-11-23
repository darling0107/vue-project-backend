package com.example.service;

import com.example.entity.User;
import com.example.mapping.UserMapping;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Resource
    UserMapping mapping;

    public List<User> findUser(){
        return mapping.findUser();
    }

    public void deleteUser(int id){
        mapping.deleteUser(id);
    }

    public void updateUser(int id, String name, String sex) {
        mapping.updateUser(id, name, sex);
    }

    public void addUser(int id, String name, String sex){
        mapping.addUser(id, name, sex);
    }
}
