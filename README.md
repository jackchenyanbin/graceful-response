<div align=center><img src="./assets/project-name.png"></div>

![](https://img.shields.io/github/license/feiniaojin/graceful-response)
[![GitHub stars](https://img.shields.io/github/stars/feiniaojin/graceful-response)](https://github.com/feiniaojin/graceful-response/stargazers)
[![GitHub forks](https://img.shields.io/github/forks/feiniaojin/graceful-response)](https://github.com/feiniaojin/graceful-response/network)
![](https://img.shields.io/github/issues/feiniaojin/graceful-response)
![Maven Central](https://img.shields.io/maven-central/v/com.feiniaojin/graceful-response)
<a href="https://hellogithub.com/repository/1fc5b7426d9a4398b53719468a2ae16a" target="_blank"><img src="https://abroad.hellogithub.com/v1/widgets/recommend.svg?rid=1fc5b7426d9a4398b53719468a2ae16a&claim_uid=CGoRi0Ug35dqj42&theme=small" alt="Featured｜HelloGitHub" /></a>

# 作者新书推荐

本项目作者的新书《悟道领域驱动设计》目前已上架各大电商平台，感兴趣的朋友可以帮忙支持一下。

<img alt="悟道领域驱动设计" src="assets/book.png" style="width: 50%">

购买链接：https://item.jd.com/14835288.html

# 1. 项目介绍

Graceful Response 是 Spring
Boot 技术体系下的响应处理解决方案，可以帮助开发者优雅地完成包括统一响应格式数据封装、全局异常处理、错误码填充、异常消息国际化等处理过程，提高开发效率，提高代码质量。欢迎
star!

![代码现状](./assets/use-gr.png)

项目及案例代码仓库如下:

| Spring Boot 版本 | 项目                                               | 案例                                                       |
|------------------|----------------------------------------------------|------------------------------------------------------------|
| 4.x              | <https://github.com/feiniaojin/graceful-response>  | <https://github.com/feiniaojin/graceful-response-example>  |
| 2.x              | <https://github.com/feiniaojin/graceful-response2> | <https://github.com/feiniaojin/graceful-response2-example> |

学习资源：

- B 站教学视频 <https://www.bilibili.com/video/BV1Wm411C7vs/>

# 2. 核心功能

- 统一返回值封装
- void 返回类型封装
- 全局异常处理
- 自定义响应体：适应不同项目的响应格式需求
- 参数校验错误码：为参数校验的异常指定错误码，支持全局的参数校验错误码
- 断言增强：执行断言时填充错误码和异常信息到 Response
- 异常别名：适配外部异常，通过注解或者配置文件的方式，为外部异常指定错误码
- 例外请求放行：支持根据路径、返回值、注解、配置等多种方式进行放行，无须担心框架冲突
- 第三方组件适配：目前已完成 Swagger、springdoc、actuator、FastJson 等框架或者组件的适配
- RESTful 支持：可以指定异常的 HTTP 状态码，并且支持统一指定
- 错误码枚举：支持定义错误码枚举，避免创建过多的异常类

更多功能，请到[文档中心](https://doc.feiniaojin.com/graceful-response/home.html)进行了解。

# 3. 感谢

感谢以下公众号或者自媒体对本项目的推广。

| 自媒体名称         | 类型  | 链接                                                  |
|---------------|-----|-----------------------------------------------------|
| 芋道源码          | 公众号 | <https://mp.weixin.qq.com/s/VG6n5IsIDez8iZkY8JK6QQ> |
| Java 面试那些事    | 公众号 | <https://mp.weixin.qq.com/s/V9MhNVj3uQRrmnrfy9KkAQ> |
| 编程奇点          | 公众号 | <https://mp.weixin.qq.com/s/cQWgivkpuXGEijRR1WRt0g> |
| macrozheng    | 公众号 | <https://mp.weixin.qq.com/s/XAHBzVRFuMJTEh8Y1Xvv4g> |
| Java 后端技术     | 公众号 | <https://mp.weixin.qq.com/s/4ssfZftGUqq0l9nW9lShLA> |
| Java 高性能架构    | 公众号 | <https://mp.weixin.qq.com/s/XImjkUExBHEklgrLnrINyw> |
| 技术老男孩         | 公众号 | <https://mp.weixin.qq.com/s/6gafudNaNTK1FRIdvNMXXw> |
| Java 知音       | 公众号 | <https://mp.weixin.qq.com/s/ZNmpTZnL2XqsPN2ayq0_4Q> |
| Java123       | 公众号 | <https://mp.weixin.qq.com/s/MF0PaawFILzNBMM78O_Pnw> |
| 程序员追风         | 公众号 | <https://mp.weixin.qq.com/s/wlY0phnXEiO7E_basxsWJw> |
| Spring源码项目进行时 | 掘金  | <https://juejin.cn/post/7367195057559371788>        |
| 京东云开发者        | 掘金  | <https://juejin.cn/post/7405158247592427560>        |

# 4. 快速入门

## 4.1 引入 Graceful Response

Graceful Response 提供两个 artifact，对应两种接入方式，按需二选一即可：

| 接入方式             | artifactId                              | 启用方式                                      |
|----------------------|-----------------------------------------|-----------------------------------------------|
| 普通方式（经典库）   | `graceful-response`                     | 启动类添加 `@EnableGracefulResponse` 显式启用 |
| Starter 方式（推荐） | `graceful-response-spring-boot-starter` | 引入依赖即零配置自动装配，无需注解            |

**普通方式**：引入核心库，默认不会自动激活，需显式开启。

```xml

<dependency>
    <groupId>com.feiniaojin</groupId>
    <artifactId>graceful-response</artifactId>
    <version>{latest.version}</version>
</dependency>
```

**Starter 方式**：引入 starter（已传递依赖核心库），引入即自动装配。

```xml

<dependency>
    <groupId>com.feiniaojin</groupId>
    <artifactId>graceful-response-spring-boot-starter</artifactId>
    <version>{latest.version}</version>
</dependency>
```

**版本选择**：请到中央仓库选择最新的版本。boot2 为独立 artifactId（graceful-response2）；boot3、boot4 共用
artifactId（graceful-response / graceful-response-spring-boot-starter），以版本后缀 -boot3 / -boot4 区分。本仓库当前基于
Spring Boot 4.x + JDK 25 构建。

> 仓库链接：<https://central.sonatype.com/artifact/com.feiniaojin/graceful-response>

## 4.2 开启 Graceful Response

### 方式一：普通方式（核心库 + 注解）

引入 `graceful-response` 核心库后，在启动类上添加 `@EnableGracefulResponse` 注解显式启用。
核心库默认不自动激活，未加注解时不会生效：

```java

@EnableGracefulResponse
@SpringBootApplication
public class ExampleApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExampleApplication.class, args);
    }
}
```

### 方式二：Starter 方式（零配置自动装配，推荐）

引入 `graceful-response-spring-boot-starter` 后，组件会在 Servlet Web 环境下自动装配， **无需再手工添加任何注解**：

```java

@SpringBootApplication
public class ExampleApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExampleApplication.class, args);
    }
}
```

> Starter 通过 `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`
> 注册 `GracefulResponseAutoConfiguration` 实现自动装配，且仅在 Servlet Web 环境下生效。
> 该注册文件只存在于 starter 模块，核心库不含自动配置，因此两种接入方式职责清晰、互不干扰。
>
> **注意：两种接入方式请二选一，不要混用。**引入 starter 后请移除启动类上的
> `@EnableGracefulResponse`：混用时 `AutoConfig` 会提前在用户配置阶段被解析，
> 其 `@ConditionalOnMissingBean` 对用户自定义 Bean（如自定义 `ResponseFactory`）的退让时机将不再得到保证。

## 4.3 示例工程（两种接入方式对照）

仓库提供两个可直接运行的示例工程，分别演示两种接入方式，二者行为完全一致：

| 示例模块                               | 接入方式     | 依赖                                    | 启动类                                               | 端口 |
|----------------------------------------|--------------|-----------------------------------------|------------------------------------------------------|------|
| `graceful-response-example`            | Starter 方式 | `graceful-response-spring-boot-starter` | 仅 `@SpringBootApplication`                          | 9090 |
| `graceful-response-example-annotation` | 普通方式     | `graceful-response`                     | `@EnableGracefulResponse` + `@SpringBootApplication` | 9091 |

示例默认**不参与构建与发布**，仅在激活 `examples` profile 时纳入 reactor：

```bash
# 构建核心库、starter 与两个示例（需 JDK 25）
mvn -Pexamples clean package

# 运行 starter 方式示例（零配置，无需注解）
java -jar graceful-response-example/target/graceful-response-example-1.0.0.jar

# 运行普通方式示例（核心库 + @EnableGracefulResponse）
java -jar graceful-response-example-annotation/target/graceful-response-example-annotation-1.0.0.jar
```

启动后可用如下接口验证统一响应包装与全局异常处理（示例配置 `response-style: 1`，返回 `{code,msg,data}`）：

| 接口                            | 说明                          | 期望响应                                                 |
|---------------------------------|-------------------------------|----------------------------------------------------------|
| `GET /demo/get?id=1`            | POJO 自动包装                 | `{"code":"0","msg":"ok","data":{"id":1,"name":"name1"}}` |
| `POST /demo/command`            | void 包装                     | `{"code":"0","msg":"ok","data":{}}`                      |
| `GET /demo/notfound`            | `@ExceptionMapper` 业务异常   | `{"code":"1404","msg":"找不到对象","data":{}}`           |
| `GET /demo/manual`              | `GracefulResponse` 手工错误码 | `{"code":"520","msg":"手工异常","data":{}}`              |
| `GET /demo/runtime`             | 原生异常默认错误码            | `{"code":"1","msg":"error","data":{}}`                   |
| `POST /demo/valid`（body `{}`） | 参数校验异常                  | `{"code":"1","msg":"name不能为空;id不能为空","data":{}}` |

> 默认构建（`mvn package`）与发布（`-Prelease`）均不包含示例模块；示例 POM 已设置 `maven.deploy.skip=true`，不会被发布。

### 4.3.1 版本管理与发布（维护者）

**版本管理**：多模块版本由根 POM 的 `<revision>` 属性统一管理（CI-friendly），
配合 `flatten-maven-plugin` 在 install/deploy 时将占位符解析为真实版本：

```bash
# 升版只改根 POM 的 <revision>，或 CI 中命令行覆盖（无需改文件）
mvn -Drevision=6.0.3 clean deploy -Prelease
```

**发布**：已迁移至 Sonatype Central Publishing（原 OSSRH 通道已停服），
由 `central-publishing-maven-plugin` 接管 deploy，整个 reactor 聚合为一个 bundle 上传：

1. 在 Central Portal 生成用户 token，配置到 `settings.xml`（勿提交到仓库）：

```xml
<server>
    <id>central</id>
    <username>${env.CENTRAL_USERNAME}</username>
    <password>${env.CENTRAL_PASSWORD}</password>
</server>
```

2. 本机配置 GPG 密钥（中央仓库要求所有构件签名）；
3. 执行发布：

```bash
mvn -Prelease clean deploy
```

默认 `autoPublish=false`：上传并通过校验后，需在 Central Portal 手动确认发布；
CI 全自动发布可将插件配置改为 `autoPublish=true`。
release 构建会自动附带 sources/javadoc jar 并完成 GPG 签名；父 POM 随同发布，保证消费者可解析依赖管理。

## 4.4 代码编写

### 4.4.1 Controller层

引入 Graceful Response 后，不需要再手工进行查询结果的封装，直接返回实际结果即可，Graceful Response 会自动完成封装的操作。

Controller 层示例如下。

```java

@Controller
public class Controller {
    @RequestMapping("/get")
    @ResponseBody
    public UserInfoView get(Long id) {
        return UserInfoView.builder().id(id).name("name" + id).build();
    }
}
```

在示例代码中，Controller 层的方法直接返回了 UserInfoView 对象，没有进行封装的操作，但经过 Graceful Response
处理后，还是得到了以下的响应结果。

```json
{
  "code": "0",
  "msg": "ok",
  "data": {
    "id": 1,
    "name": "name1"
  }
}
```

而对于命令操作（Command，即写操作）尽量不返回数据，因此写操作的方法的返回值应该是 void，Graceful
Response 对于对于返回值类型 void 的方法，也会自动进行封装。

```java
public class Controller {
    @RequestMapping("/command")
    @ResponseBody
    public void command() {
        //业务操作
    }
}
```

成功调用该接口，将得到：

```json
{
  "code": "0",
  "msg": "ok",
  "data": {}
}
```

不再需要在Controller中手工封装Result/Response进行返回。

### 4.4.2 Service 层

在引入 Graceful Response 前，有的开发者为了在接口中返回异常码，直接将 Service 层方法定义为 Response，淹没了方法的正常返回值，非常不优雅。

例如以下伪代码：

```java
/**
 * 直接返回Response的Service
 * 不规范
 */
public interface Service {
    Reponse commandMethod(Command command);
}
```

Graceful Response 通过多种机制，可以异常和错误码关联起来，这样 Service层方法就不需要再维护 Response 的响应码了，直接抛出业务异常即可。

- 方法一

使用@ExceptionMapper 注解修饰业务异常，提供错误码和错误提示，再由业务方法直接抛出该异常。

业务异常定义：

```java
/**
 * NotFoundException的定义，使用@ExceptionMapper注解修饰
 * code:代表接口的异常码
 * msg:代表接口的异常提示
 */
@ExceptionMapper(code = "1404", msg = "找不到对象")
public class NotFoundException extends RuntimeException {

}
```

Service 接口直接抛异常：

```java
public class QueryServiceImpl implements QueryService {
    @Resource
    private UserInfoMapper mapper;

    public UserInfoView queryOne(Query query) {
        UserInfo userInfo = mapper.findOne(query.getId());
        if (Objects.isNull(userInfo)) {
            //这里直接抛自定义异常
            throw new NotFoundException();
        }
        //……后续业务操作
    }
}
```

当 Service 层的 queryOne 方法抛出 NotFoundException 时，Graceful
Response 会进行异常捕获，并将 NotFoundException 对应的异常码和异常信息封装到统一的响应对象中，最终接口返回以下 JSON。

```json
{
  "code": "1404",
  "msg": "找不到对象",
  "data": {}
}
```

- 方法二

方法一有可能导致定义过多的业务异常类，还可以通过使用GracefulResponse工具类进行异常抛出。

```java

@GetMapping("/raiseException0")
public void raiseException0() {
    //直接指定错误码和提示信息
    GracefulResponse.raiseException("520", "测试手工异常0");
}


@GetMapping("/raiseException1")
public void raiseException1() {
    try {

    } catch (Exception e) {
        //包装异常并继续抛出
        GracefulResponse.raiseException("1314", "测试手工异常1", e);
    }
}


@GetMapping("/test0")
public void test0() {
    //抛出异常枚举
    GracefulResponse.raiseException(ExceptionEnum.CUSTOM_EXCEPTION);
}
```

# 5. 使用文档

链接如下：

```text
https://doc.feiniaojin.com/graceful-response/home.html
```

[点击访问文档中心](https://doc.feiniaojin.com/graceful-response/home.html)

# 6. 交流和反馈

欢迎通过以下二维码联系作者、并加入 Graceful Response 用户交流群，申请好友时请备注“GR”。

<div><img src="./assets/qr.jpg" style="width: 50%"/></div>

公众号: 悟道领域驱动设计

<div><img src="./assets/gzh.jpg" style="width: 50%"/></div>

# 7. 贡献者

<a href="https://github.com/feiniaojin/graceful-response/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=feiniaojin/graceful-response" />
</a>
