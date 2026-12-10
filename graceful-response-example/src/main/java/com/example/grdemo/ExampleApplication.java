package com.example.grdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 示例启动类。
 *
 * <p>
 * 注意：这里【没有】@EnableGracefulResponse。
 * 仅引入 graceful-response-spring-boot-starter 依赖，即由 starter 自动装配生效。
 * </p>
 */
@SpringBootApplication
public class ExampleApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExampleApplication.class, args);
    }
}
