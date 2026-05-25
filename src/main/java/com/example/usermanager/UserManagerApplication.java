package com.example.usermanager;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

import javax.sql.DataSource;

@SpringBootApplication
@EnableMethodSecurity
public class UserManagerApplication implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    public static void main(String[] args) {
        SpringApplication.run(UserManagerApplication.class, args);
    }

    // Hàm này sẽ tự chạy ngay khi ứng dụng khởi động xong
    @Override
    public void run(String... args) throws Exception {
        System.out.println("==================================================");
        System.out.println("DATABASE ĐANG KẾT NỐI LÀ: " + dataSource.getConnection().getMetaData().getURL());
        System.out.println("==================================================");
    }
}