package com.feiniaojin.gracefulresponse.autoconfig;

import com.feiniaojin.gracefulresponse.GracefulResponseAutoConfiguration;
import com.feiniaojin.gracefulresponse.GracefulResponseProperties;
import com.feiniaojin.gracefulresponse.advice.lifecycle.exception.BeforeControllerAdviceProcess;
import com.feiniaojin.gracefulresponse.api.ResponseFactory;
import com.feiniaojin.gracefulresponse.api.ResponseStatusFactory;
import com.feiniaojin.gracefulresponse.defaults.DefaultResponseFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.http.converter.autoconfigure.HttpMessageConvertersAutoConfiguration;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.boot.test.context.runner.WebApplicationContextRunner;
import org.springframework.boot.webmvc.autoconfigure.WebMvcAutoConfiguration;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.URL;
import java.util.Enumeration;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * {@link GracefulResponseAutoConfiguration} 的正式测试用例.
 *
 * <p>
 * 使用 Spring Boot 的 {@code ApplicationContextRunner} 模拟容器装配，
 * 验证 Starter 自动配置在 Servlet Web 环境下生效、在非 Web 环境下退让、
 * 支持 {@code @ConditionalOnMissingBean} 覆盖以及条件属性开关。
 * </p>
 *
 * @author qinyujie
 */
class GracefulResponseAutoConfigurationTest {

    private final WebApplicationContextRunner webRunner = new WebApplicationContextRunner()
        .withConfiguration(AutoConfigurations.of(
            HttpMessageConvertersAutoConfiguration.class,
            WebMvcAutoConfiguration.class,
            GracefulResponseAutoConfiguration.class));

    private final ApplicationContextRunner nonWebRunner = new ApplicationContextRunner()
        .withConfiguration(AutoConfigurations.of(GracefulResponseAutoConfiguration.class));

    @Test
    @DisplayName("Servlet Web 环境下自动装配核心 Bean")
    void registersCoreBeansInServletWebContext() {
        webRunner.run(context -> assertThat(context)
            .hasSingleBean(GracefulResponseAutoConfiguration.class)
            .hasBean("grNotVoidResponseBodyAdvice")
            .hasBean("grVoidResponseBodyAdvice")
            .hasBean("adviceSupport")
            .hasBean("exceptionAliasRegister")
            .hasBean("init")
            .hasBean("frameworkExceptionAdvice")
            .hasBean("dataExceptionAdvice")
            .hasBean("defaultGlobalExceptionAdvice")
            .hasBean("defaultValidationExceptionAdvice")
            .hasBean("rejectStrategy")
            .hasBean("releaseExceptionHandlerExceptionResolver"));
    }

    @Test
    @DisplayName("装配默认的工厂与生命周期处理策略")
    void registersDefaultStrategyBeans() {
        webRunner.run(context -> {
            assertThat(context).hasSingleBean(ResponseFactory.class);
            assertThat(context).hasSingleBean(ResponseStatusFactory.class);
            assertThat(context).hasSingleBean(BeforeControllerAdviceProcess.class);
            assertThat(context.getBean(ResponseFactory.class)).isInstanceOf(DefaultResponseFactory.class);
        });
    }

    @Test
    @DisplayName("非 Web 环境下不生效(ConditionalOnWebApplication)")
    void doesNotRegisterBeansWithoutServletWebApplication() {
        nonWebRunner.run(context -> assertThat(context)
            .doesNotHaveBean(GracefulResponseAutoConfiguration.class)
            .doesNotHaveBean("grVoidResponseBodyAdvice")
            .doesNotHaveBean("adviceSupport"));
    }

    @Test
    @DisplayName("用户自定义 ResponseFactory 时自动配置退让(ConditionalOnMissingBean)")
    void backsOffForUserProvidedResponseFactory() {
        webRunner.withUserConfiguration(CustomResponseFactoryConfiguration.class).run(context -> {
            assertThat(context).hasSingleBean(ResponseFactory.class);
            assertThat(context.getBean(ResponseFactory.class))
                .isInstanceOf(CustomResponseFactory.class);
            assertThat(context).doesNotHaveBean("responseBeanFactory");
        });
    }

    @Test
    @DisplayName("i18n 属性控制 grMessageSource 的创建")
    void messageSourceConditionalOnI18nProperty() {
        webRunner.run(context -> assertThat(context).doesNotHaveBean("grMessageSource"));
        webRunner.withPropertyValues("graceful-response.i18n=true").run(context -> {
            assertThat(context).hasBean("grMessageSource");
            assertThat(context.getBean("grMessageSource")).isInstanceOf(MessageSource.class);
        });
    }

    @Test
    @DisplayName("配置属性绑定到 GracefulResponseProperties")
    void bindsConfigurationProperties() {
        webRunner.withPropertyValues(
            "graceful-response.default-error-code=A0001",
            "graceful-response.print-exception-in-global-advice=true").run(context -> {
            GracefulResponseProperties properties = context.getBean(GracefulResponseProperties.class);
            assertThat(properties.getDefaultErrorCode()).isEqualTo("A0001");
            assertThat(properties.isPrintExceptionInGlobalAdvice()).isTrue();
        });
    }

    @Test
    @DisplayName("自动配置类通过 AutoConfiguration.imports 正确注册")
    void isRegisteredInAutoConfigurationImports() throws Exception {
        assertThat(GracefulResponseAutoConfiguration.class.isAnnotationPresent(AutoConfiguration.class))
            .as("auto-configuration class should be annotated with @AutoConfiguration")
            .isTrue();

        String resource = "META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports";
        Enumeration<URL> urls = GracefulResponseAutoConfiguration.class.getClassLoader().getResources(resource);
        boolean registered = false;
        while (urls.hasMoreElements()) {
            String content = new String(urls.nextElement().openStream().readAllBytes());
            if (content.contains(GracefulResponseAutoConfiguration.class.getName())) {
                registered = true;
                break;
            }
        }
        assertThat(registered)
            .as("imports file should register GracefulResponseAutoConfiguration")
            .isTrue();
    }

    @Configuration(proxyBeanMethods = false)
    static class CustomResponseFactoryConfiguration {
        @Bean
        ResponseFactory customResponseFactory() {
            return new CustomResponseFactory();
        }
    }

    static class CustomResponseFactory extends DefaultResponseFactory {
    }
}
