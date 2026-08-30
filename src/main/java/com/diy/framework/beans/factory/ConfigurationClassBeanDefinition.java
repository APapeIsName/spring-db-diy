package com.diy.framework.beans.factory;

import com.diy.framework.context.annotation.Bean;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/**
 * {@code @Bean} 메서드로 만드는 정의.
 * 빈의 타입은 메서드의 반환 타입이므로, 인터페이스를 반환하면 인터페이스로 등록된다.
 */
public class ConfigurationClassBeanDefinition implements BeanDefinition {

    private final Class<?> beanClass;
    private final String beanName;
    private final Method factoryMethod;
    private final String factoryBeanName;

    public ConfigurationClassBeanDefinition(final Method factoryMethod, final String factoryBeanName) {
        this.factoryMethod = factoryMethod;
        this.factoryBeanName = factoryBeanName;
        this.beanClass = factoryMethod.getReturnType();

        final Bean bean = factoryMethod.getAnnotation(Bean.class);
        this.beanName = bean.value().isBlank() ? factoryMethod.getName() : bean.value();
    }

    @Override
    public Class<?> getBeanClass() {
        return beanClass;
    }

    @Override
    public String getBeanName() {
        return beanName;
    }

    @Override
    public Method getFactoryMethod() {
        return factoryMethod;
    }

    @Override
    public String getFactoryBeanName() {
        return factoryBeanName;
    }

    @Override
    public List<Class<?>> getArgumentTypes() {
        return Arrays.stream(factoryMethod.getParameterTypes()).toList();
    }
}
