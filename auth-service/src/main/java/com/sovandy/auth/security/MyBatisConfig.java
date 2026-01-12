package com.sovandy.auth.security;

import org.mybatis.spring.annotation.MapperScan;
import org.mybatis.spring.boot.autoconfigure.ConfigurationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;

@Configuration
@MapperScan("com.sovandy.auth.mapper")
public class MyBatisConfig {

    @Bean
    public org.mybatis.spring.boot.autoconfigure.ConfigurationCustomizer mybatisConfigurationCustomizer() {
        return configuration -> configuration.getTypeHandlerRegistry()
                .register(UUID.class, com.sovandy.auth.security.UUIDTypeHandler.class);
    }
}
