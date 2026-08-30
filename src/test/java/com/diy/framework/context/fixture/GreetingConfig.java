package com.diy.framework.context.fixture;

import com.diy.framework.context.annotation.Bean;
import com.diy.framework.context.annotation.Component;

@Component
public class GreetingConfig {

    @Bean
    public GreetingFormatter greetingFormatter() {
        return message -> "[" + message + "]";
    }
}
