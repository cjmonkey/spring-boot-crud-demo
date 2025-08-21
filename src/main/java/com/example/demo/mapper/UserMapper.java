package com.example.demo.mapper;

import com.example.demo.model.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    // 注解方式的 SQL
    @Insert("INSERT INTO users(username, password, email, phone, status) VALUES(#{username}, #{password}, #{email}, #{phone}, #{status})")
    void insertUser(User user);

    @Select("SELECT * FROM users WHERE id = #{id}")
    User findById(Long id);

    @Select("SELECT * FROM users")
    List<User> findAll();

    @Update("UPDATE users SET username=#{username}, password=#{password}, email=#{email}, phone=#{phone}, status=#{status} WHERE id=#{id}")
    void updateUser(User user);

    @Delete("DELETE FROM users WHERE id = #{id}")
    void deleteUser(Long id);

    // 注解方式查询：通过 email 查找用户
    @Select("SELECT * FROM users WHERE email = #{email}")
    User findByEmail(String email);

    // XML 映射方式查询：通过 username 查找用户
    User findByUsername(String username);
}
