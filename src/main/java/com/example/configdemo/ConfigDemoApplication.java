package com.example.configdemo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication @RestController public class ConfigDemoApplication {
    public static void main(String[] args){ SpringApplication.run(ConfigDemoApplication.class, args); }
    @Value("${app.message}") private String message;
    @Value("${app.environment}") private String environment;
    @Value("${spring.datasource.username:unset}") private String dbUser;
    @GetMapping("/hello") public Map<String,String> hello(){ return Map.of("message", message, "environment", environment, "datasourceUser", dbUser); }
}
