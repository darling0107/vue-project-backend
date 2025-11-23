package com.example.mapping;

import com.example.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapping {
    @Select("select * from student")
    List<User> findUser();

    @Select("delete from student where sid = ${id}")
    void deleteUser(int id);

    @Select("update student set name = '${name}', sex = '${sex}' where sid = ${id}")
    void updateUser(int id, String name, String sex);

    @Select("insert into student value (${id}, '${name}', '${sex}')")
    void addUser(int id, String name, String sex);
}
