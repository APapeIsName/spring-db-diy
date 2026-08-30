package com.diy.framework.beans.factory;

import com.diy.framework.context.annotation.Autowired;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.List;

/**
 * {@code @Component} 가 붙은 클래스를 생성자로 만드는 정의.
 */
public class AnnotatedGenericBeanDefinition implements BeanDefinition {

    private final Class<?> beanClass;
    private final String beanName;
    private final Constructor<?> constructor;

    public AnnotatedGenericBeanDefinition(final Class<?> beanClass) {
        this.beanClass = beanClass;
        this.beanName = beanClass.getSimpleName();
        this.constructor = findConstructor(beanClass);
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
    public Constructor<?> getFactoryMethod() {
        return constructor;
    }

    @Override
    public String getFactoryBeanName() {
        return null;
    }

    @Override
    public List<Class<?>> getArgumentTypes() {
        return Arrays.stream(constructor.getParameterTypes()).toList();
    }

    private Constructor<?> findConstructor(final Class<?> beanClass) {
        final Constructor<?>[] constructors = beanClass.getDeclaredConstructors();

        if (constructors.length == 1) {
            return constructors[0];
        }

        final Constructor<?>[] autowired = Arrays.stream(constructors)
                .filter(constructor -> constructor.isAnnotationPresent(Autowired.class))
                .toArray(Constructor[]::new);

        if (autowired.length != 1) {
            throw new IllegalStateException("생성자가 여러 개입니다. @Autowired 로 하나를 지정하세요. " + beanClass.getName());
        }

        return autowired[0];
    }
}
