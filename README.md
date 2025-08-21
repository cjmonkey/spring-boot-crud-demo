# spring-boot-crud-demo

## 注意：
```text
1. pom.xml 中，需要特别注意 打包 方式
    以 jar 打包，可以直接 java -jar target\demo-0.0.1-SNAPSHOT.jar 运行
    以 war 打包，可以放到 tomcat 中运行
    
2. src/main/java/com/example/demo/DemoApplication.java
    启动类中，有2种启动方式
        1. 以jar的方式启动
            注释部分就是
        2. 配置为 Spring Boot Web 应用，继而生成 war 包可以放到 tomcat 中
            public class DemoApplication extends SpringBootServletInitializer {
            ...
            }
```

`https://start.spring.io/`

```text
使用spring-boot，提供一套有CRUD接口的脚手架代码，操作的数据，例如用户的信息数据（id、用户名、密码，等一些常见数据）
使用mysql数据库：172.31.0.59，root，P@ssw0rd..
提供完整的项目示例，mapper等，复制即用。

Dependencies
Lombok Developer Tools
    Java annotation library which helps to reduce boilerplate code.

Spring Web Web
    Build web, including RESTful, applications using Spring MVC. Uses Apache Tomcat as the default embedded container.

MyBatis Framework SQL
    Persistence framework with support for custom SQL, stored procedures and advanced mappings. MyBatis couples objects with stored procedures or SQL statements using a XML descriptor or annotations.

MySQL Driver SQL
    MySQL JDBC driver.

Spring Boot DevTools Developer Tools
    Provides fast application restarts, LiveReload, and configurations for enhanced development experience.
```

pom.xml参考如下(start.spring.io生成的)
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.5.4</version>
        <relativePath/> <!-- lookup parent from repository -->
    </parent>
    <groupId>com.example</groupId>
    <artifactId>demo</artifactId>
    <version>0.0.1-SNAPSHOT</version>
    <packaging>war</packaging>
    <name>demo</name>
    <description>Demo project for Spring Boot</description>
    <url/>
    <licenses>
        <license/>
    </licenses>
    <developers>
        <developer/>
    </developers>
    <scm>
        <connection/>
        <developerConnection/>
        <tag/>
        <url/>
    </scm>
    <properties>
        <java.version>24</java.version>
    </properties>
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.mybatis.spring.boot</groupId>
            <artifactId>mybatis-spring-boot-starter</artifactId>
            <version>3.0.5</version>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-devtools</artifactId>
            <scope>runtime</scope>
            <optional>true</optional>
        </dependency>
        <dependency>
            <groupId>com.mysql</groupId>
            <artifactId>mysql-connector-j</artifactId>
            <scope>runtime</scope>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <optional>true</optional>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-tomcat</artifactId>
            <scope>provided</scope>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.mybatis.spring.boot</groupId>
            <artifactId>mybatis-spring-boot-starter-test</artifactId>
            <version>3.0.5</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <configuration>
                    <annotationProcessorPaths>
                        <path>
                            <groupId>org.projectlombok</groupId>
                            <artifactId>lombok</artifactId>
                        </path>
                    </annotationProcessorPaths>
                </configuration>
            </plugin>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
                <configuration>
                    <excludes>
                        <exclude>
                            <groupId>org.projectlombok</groupId>
                            <artifactId>lombok</artifactId>
                        </exclude>
                    </excludes>
                </configuration>
            </plugin>
        </plugins>
    </build>

</project>
```

## 数据库表结构

在 MySQL 中创建一个 users 表，使用以下 SQL：
```sql
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    status VARCHAR(20),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO users (username, password, email, phone, status, create_time, update_time)
VALUES 
('user1', '123456', 'user1@lab.com', '12300000000', 'active', NOW(), NOW()),
('user2', '123456', 'user2@lab.com', '12300000000', 'inactive', NOW(), NOW()),
('admin', 'admin123', 'admin@example.com', '1112233445', 'active', NOW(), NOW());
```

说明：
如果项目中同时存在 application.properties 和 application.yml 文件，Spring Boot 会 优先加载 application.yml 文件


## 目录结构
```text
src/
 ├── main/
 │    ├── java/
 │    │    └── com/
 │    │         └── example/
 │    │             └── demo/
 │    │                 ├── DemoApplication.java          # 启动类
 │    │                 ├── controller/
 │    │                 │    └── UserController.java      # 用户控制器
 │    │                 ├── mapper/
 │    │                 │    ├── UserMapper.java          # 用户 Mapper 接口
 │    │                 │    └── UserMapper_xxx.xml       # MyBatis Mapper XML
 │    │                 ├── model/
 │    │                 │    └── User.java                # 用户模型类
 │    │                 └── service/
 │    │                      └── UserService.java         # 用户服务类
 │    ├── resources/
 │    │    ├── application.yml                            # 配置文件（优先级更高）
 │    │    ├── application.properties                     # 配置文件（可选）
 │    │    ├── mapper/
 │    │    │    └── UserMapper.xml                        # MyBatis 的 XML 文件
 │    │    ├── sql/
 │    │    │    └── schema.sql                            # 数据库初始化脚本
 │    │    └── static/                                    # 静态资源目录（如图片、JS、CSS）
 │    │    └── templates/                                 # 模板文件（如 Thymeleaf 模板）
 │    └── resources/                                      # 其他资源文件
 ├── test/
 │    ├── java/
 │    │    └── com/
 │    │         └── example/
 │    │             └── demo/
 │    │                 └── DemoApplicationTests.java      # 测试类
 │    └── resources/                                      # 测试资源文件
 │
 └── pom.xml 
 └── README.md                                            # 项目说明文件
 └── test.md                                               # 其他文档
```

## src/main/java/com/example/demo/controller/UserController.java
```java
package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // 获取所有用户
    @GetMapping
    public List<User> getAllUsers() {
        return userService.findAll();
    }

    // 根据 ID 获取用户
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.findById(id);
    }

    // 根据 Email 获取用户
    @GetMapping("/email/{email}")
    public User getUserByEmail(@PathVariable String email) {
        return userService.findByEmail(email);
    }

    // 根据 Username 获取用户
    @GetMapping("/username/{username}")
    public User getUserByUsername(@PathVariable String username) {
        return userService.findByUsername(username);
    }

    // 创建用户
    @PostMapping
    public void createUser(@RequestBody User user) {
        userService.insertUser(user);
    }

    // 更新用户
    @PutMapping("/{id}")
    public void updateUser(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        userService.updateUser(user);
    }

    // 删除用户
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}

```

## src/main/java/com/example/demo/mapper/UserMapper.java
```java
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

```

## src/main/java/com/example/demo/model/User.java
```java
package com.example.demo.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private String status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

```

## src/main/java/com/example/demo/service/UserService.java
```java
package com.example.demo.service;

import com.example.demo.mapper.UserMapper;
import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    // 获取所有用户
    public List<User> findAll() {
        return userMapper.findAll();
    }

    // 根据 ID 获取用户
    public User findById(Long id) {
        return userMapper.findById(id);
    }

    // 根据 Email 获取用户
    public User findByEmail(String email) {
        return userMapper.findByEmail(email);
    }

    // 根据 Username 获取用户
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    // 插入用户
    public void insertUser(User user) {
        userMapper.insertUser(user);
    }

    // 更新用户
    public void updateUser(User user) {
        userMapper.updateUser(user);
    }

    // 删除用户
    public void deleteUser(Long id) {
        userMapper.deleteUser(id);
    }
}

```

## src/main/java/com/example/demo/DemoApplication.java

### 以 jar 包 直接运行，可以这样写
```java
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

### 以war包，放到 tomcat中
```java
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class DemoApplication extends SpringBootServletInitializer {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

## src/main/resources/mapper/UserMapper.xml
```xml
<?xml version="1.0" encoding="UTF-8" ?>
<mapper namespace="com.example.demo.mapper.UserMapper">

    <!-- 注解方式的 SQL -->
    <insert id="insertUser" useGeneratedKeys="true" keyProperty="id">
        INSERT INTO users(username, password, email, phone, status)
        VALUES(#{username}, #{password}, #{email}, #{phone}, #{status})
    </insert>

    <select id="findById" resultType="com.example.demo.model.User">
        SELECT * FROM users WHERE id = #{id}
    </select>

    <select id="findAll" resultType="com.example.demo.model.User">
        SELECT * FROM users
    </select>

    <update id="updateUser">
        UPDATE users
        SET username=#{username}, password=#{password}, email=#{email}, phone=#{phone}, status=#{status}
        WHERE id=#{id}
    </update>

    <delete id="deleteUser">
        DELETE FROM users WHERE id = #{id}
    </delete>

    <!-- XML 映射方式查询：通过 username 查找用户 -->
    <select id="findByUsername" resultType="com.example.demo.model.User">
        SELECT * FROM users WHERE username = #{username}
    </select>

</mapper>

```

## src/main/resources/sql/schema.sq
```sql
CREATE DATABASE IF NOT EXISTS user_management;
USE user_management;

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    status VARCHAR(20),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO users (username, password, email, phone, status, create_time, update_time)
VALUES
('user1', '123456', 'user1@lab.com', '12300000000', 'active', NOW(), NOW()),
('user2', '123456', 'user2@lab.com', '12300000000', 'inactive', NOW(), NOW()),
('admin', 'admin123', 'admin@example.com', '1112233445', 'active', NOW(), NOW());
```

## src/main/resources/application.properties
```text
spring.datasource.url=jdbc:mysql://172.31.0.59:3306/test?useSSL=false&serverTimezone=UTC
spring.datasource.username=admin
spring.datasource.password=P@ssw0rd..
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

mybatis.mapper-locations=classpath:/mappers/*.xml
mybatis.type-aliases-package=com.example.demo.model

```

## src/main/resources/application.yml
```yaml
spring:
  datasource:
    url: jdbc:mysql://172.31.0.59:3306/test?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: admin
    password: P@ssw0rd..
    driver-class-name: com.mysql.cj.jdbc.Driver

mybatis:
  mapper-locations: classpath:mapper/*.xml
  configuration:
    map-underscore-to-camel-case: true

server:
  port: 8080

logging:
  level:
    com.example.demo.mapper: DEBUG
```

## pom.xml
## README.md
## test.md