package com.diy.framework.context.fixture;

import com.diy.framework.context.annotation.Component;

@Component
public class GreetingRepository {

    public String find() {
        return "hello";
    }
}
