package com.feiniaojin.gracefulresponse;

import org.springframework.context.annotation.Import;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


/**
 * 注解启动全局结果处理的入口.
 *
 * <p>
 * 适用于普通方式接入（仅引入核心库 graceful-response）。
 * 若已引入 graceful-response-spring-boot-starter，请移除本注解，二者不要混用：
 * 混用时 AutoConfig 会提前在用户配置阶段被解析，
 * 其 ConditionalOnMissingBean 对用户自定义 Bean 的退让时机将不再得到保证。
 * </p>
 *
 * @author <a href="mailto:943868899@qq.com">Yujie</a>
 * @version 0.1
 * @since 0.1
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Inherited
@Import(AutoConfig.class)
public @interface EnableGracefulResponse {
}
