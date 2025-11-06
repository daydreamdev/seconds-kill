package com.daydreamdev.secondskill.common;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Mock配置类
 * 当配置文件中mock.enabled=true时生效
 * @auther G.Fukang
 * @date 6/10 14:36
 */
@Configuration
@ConditionalOnProperty(name = "mock.enabled", havingValue = "true")
public class MockConfig {
    // 可以在这里配置mock相关的bean
}