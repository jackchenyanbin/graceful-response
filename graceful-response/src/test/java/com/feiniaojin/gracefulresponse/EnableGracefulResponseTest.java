package com.feiniaojin.gracefulresponse;

import com.feiniaojin.gracefulresponse.api.ResponseFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.http.converter.autoconfigure.HttpMessageConvertersAutoConfiguration;
import org.springframework.boot.test.context.runner.WebApplicationContextRunner;
import org.springframework.boot.webmvc.autoconfigure.WebMvcAutoConfiguration;
import org.springframework.context.annotation.Configuration;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 核心库「普通方式接入」契约测试.
 *
 * <p>
 * 核心库不携带自动配置注册文件，默认不会自动激活；
 * 只有显式添加 {@link EnableGracefulResponse} 才会装配全局响应处理。
 * </p>
 *
 * @author qinyujie
 */
class EnableGracefulResponseTest {

    private final WebApplicationContextRunner runner = new WebApplicationContextRunner()
        .withConfiguration(AutoConfigurations.of(
            HttpMessageConvertersAutoConfiguration.class,
            WebMvcAutoConfiguration.class));

    @Test
    @DisplayName("显式 @EnableGracefulResponse 时装配核心 Bean")
    void annotationEnablesGracefulResponse() {
        runner.withUserConfiguration(EnabledApplication.class).run(context -> assertThat(context)
            .hasBean("grVoidResponseBodyAdvice")
            .hasBean("grNotVoidResponseBodyAdvice")
            .hasBean("adviceSupport")
            .hasSingleBean(ResponseFactory.class));
    }

    @Test
    @DisplayName("核心库默认不自动激活(未加注解且无 starter)")
    void coreDoesNotAutoActivateByDefault() {
        runner.withUserConfiguration(PlainApplication.class).run(context -> assertThat(context)
            .doesNotHaveBean("adviceSupport")
            .doesNotHaveBean("grVoidResponseBodyAdvice")
            .doesNotHaveBean(ResponseFactory.class));
    }

    @Configuration(proxyBeanMethods = false)
    @EnableGracefulResponse
    static class EnabledApplication {
    }

    @Configuration(proxyBeanMethods = false)
    @EnableAutoConfiguration
    static class PlainApplication {
    }
}
