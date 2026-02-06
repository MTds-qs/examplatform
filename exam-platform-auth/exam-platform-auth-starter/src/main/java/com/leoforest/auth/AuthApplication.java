package com.leoforest.auth;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * 登录鉴权微服务启动类
 *
 **/
@SpringBootApplication
@ComponentScan("com.leoforest")
@MapperScan("com.leoforest.**.mapper")
public class AuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthApplication.class);
    }

}

