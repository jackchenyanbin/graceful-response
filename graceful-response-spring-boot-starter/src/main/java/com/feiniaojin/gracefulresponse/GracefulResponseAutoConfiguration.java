package com.feiniaojin.gracefulresponse;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.webmvc.autoconfigure.WebMvcAutoConfiguration;
import org.springframework.context.annotation.Import;

/**
 * Graceful Response 自动配置类.
 *
 * <p>
 * 通过 Spring Boot Starter 的自动配置机制注册,引入依赖后无需再手工添加
 * {@link EnableGracefulResponse} 注解即可启用全局响应处理。
 * 该类在 Web 环境下生效,并且排在 Spring MVC 自动配置之后,
 * 以便覆盖框架默认的异常解析器与消息转换器。
 * </p>
 *
 * @author <a href="mailto:943868899@qq.com">Yujie</a>
 * @version 0.1
 * @since 6.0.2
 */
@AutoConfiguration(after = WebMvcAutoConfiguration.class)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@Import(AutoConfig.class)
public class GracefulResponseAutoConfiguration {
}
