package com.diy.framework.context.fixture;

import com.diy.framework.context.annotation.Component;

@Component
public class GreetingService {

    private final GreetingRepository greetingRepository;

    public GreetingService(final GreetingRepository greetingRepository) {
        this.greetingRepository = greetingRepository;
    }

    public GreetingRepository getGreetingRepository() {
        return greetingRepository;
    }

    public String greet() {
        return greetingRepository.find();
    }
}
