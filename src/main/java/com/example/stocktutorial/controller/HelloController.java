package com.example.stocktutorial.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @RestController = @Controller + @ResponseBody
 * 意思是：这个类里的方法，返回值直接变成 JSON 写回浏览器
 */
@RestController
@RequestMapping("/api")  // 所有接口都以 /api 开头
public class HelloController {

    /**
     * @GetMapping("/hello") 表示：
     * 当浏览器访问 GET http://localhost:8080/api/hello 时，执行这个方法
     */
    @GetMapping("/hello")
    public Map<String, Object> hello() {
        // 返回一个 Map，Spring 会自动转成 JSON
        return Map.of(
                "code", 200,
                "message", "Hello, 股票交易系统! 你的第一个Spring Boot接口跑通了!"
        );
    }
}
