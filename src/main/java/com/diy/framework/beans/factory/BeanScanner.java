package com.diy.framework.beans.factory;

import org.reflections.Reflections;

import java.lang.annotation.Annotation;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 클래스패스를 뒤져 애너테이션이 붙은 클래스를 찾는다.
 */
public class BeanScanner {

    private final Reflections reflections;

    public BeanScanner(final String... basePackages) {
        this.reflections = new Reflections((Object[]) basePackages);
    }

    public Set<Class<?>> scanTypesAnnotatedWith(final Class<? extends Annotation> annotation) {
        return reflections.getTypesAnnotatedWith(annotation).stream()
                .filter(type -> !type.isAnnotation() && !type.isInterface())
                .collect(Collectors.toSet());
    }
}
