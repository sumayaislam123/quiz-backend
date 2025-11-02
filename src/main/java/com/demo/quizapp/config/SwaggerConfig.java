package com.demo.quizapp.config;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI quizAppOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Quiz App API")
                        .description("Spring Boot REST API for Quiz Management")
                        .version("1.0.0"));
    }
}
