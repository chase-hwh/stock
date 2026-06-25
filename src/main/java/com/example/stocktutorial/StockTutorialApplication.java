package com.example.stocktutorial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @SpringBootApplication 是三个注解的合体：
 * 1. @Configuration   —— 允许在类里定义 Bean
 * 2. @EnableAutoConfiguration —— Spring Boot 自动配置（核心魔法）
 * 3. @ComponentScan   —— 自动扫描当前包下所有 @Controller、@Service 等
 */
@SpringBootApplication
public class StockTutorialApplication {

    public static void main(String[] args) {
        // 这一行启动整个 Spring Boot 应用，内嵌 Tomcat 会自动跑起来
        SpringApplication.run(StockTutorialApplication.class, args);
    }
}
