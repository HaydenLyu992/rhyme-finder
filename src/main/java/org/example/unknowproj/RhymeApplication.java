package org.example.unknowproj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/**
 * 中文说唱韵脚检索工具 — 启动类
 */
@SpringBootApplication
@EnableCaching
public class RhymeApplication {
    public static void main(String[] args) {
        SpringApplication.run(RhymeApplication.class, args);
    }
}
