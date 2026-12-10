package com.example.grannotation.controller;

import com.example.grannotation.dto.UserInfoCommand;
import com.example.grannotation.dto.UserInfoView;
import com.example.grannotation.exception.NotFoundException;
import com.feiniaojin.gracefulresponse.GracefulResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 演示控制器：直接返回业务对象 / void / 抛异常，均不手工包装 Response。
 * 与 starter 示例保持一致，便于对照两种接入方式的行为。
 */
@RestController
@RequestMapping("/demo")
public class DemoController {

    /**
     * 统一响应包装：直接返回 POJO。
     * GET /demo/get?id=1
     */
    @GetMapping("/get")
    public UserInfoView get(@RequestParam Long id) {
        return new UserInfoView(id, "name" + id);
    }

    /**
     * void 返回类型包装。
     * POST /demo/command
     */
    @PostMapping("/command")
    public void command() {
        // 业务写操作，无返回值
    }

    /**
     * 全局异常处理：@ExceptionMapper 业务异常。
     * GET /demo/notfound
     */
    @GetMapping("/notfound")
    public UserInfoView notFound() {
        throw new NotFoundException();
    }

    /**
     * 全局异常处理：GracefulResponse 手工指定错误码。
     * GET /demo/manual
     */
    @GetMapping("/manual")
    public void manual() {
        GracefulResponse.raiseException("520", "手工异常");
    }

    /**
     * 全局异常处理：未映射的原生运行时异常，走默认错误码。
     * GET /demo/runtime
     */
    @GetMapping("/runtime")
    public UserInfoView runtime() {
        throw new IllegalStateException("boom");
    }

    /**
     * 参数校验异常的全局处理。
     * POST /demo/valid  body: {}
     */
    @PostMapping("/valid")
    public void valid(@RequestBody @Validated UserInfoCommand command) {
        // 校验通过才会进入
    }
}
