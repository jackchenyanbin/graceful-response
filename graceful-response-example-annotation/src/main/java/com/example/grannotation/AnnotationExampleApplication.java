package com.example.grannotation;

import com.feiniaojin.gracefulresponse.EnableGracefulResponse;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 普通方式接入示例启动类。
 *
 * <p>
 * 仅引入核心库 graceful-response（非 starter），核心库默认不自动激活，
 * 必须显式添加 {@link EnableGracefulResponse} 才会启用全局响应处理。
 * </p>
 */
@EnableGracefulResponse
@SpringBootApplication
public class AnnotationExampleApplication {

    public static void main(String[] args) {
        SpringApplication.run(AnnotationExampleApplication.class, args);
    }
}
