package com.diy.framework.beans.factory;

import java.lang.reflect.Executable;
import java.util.List;

/**
 * 빈을 어떻게 만들지에 대한 설명서.
 * 컨테이너는 이 정보만 보고 인스턴스를 만든다.
 */
public interface BeanDefinition {

    Class<?> getBeanClass();

    String getBeanName();

    /** 인스턴스를 만들 때 호출할 생성자 또는 팩토리 메서드. */
    Executable getFactoryMethod();

    /** 팩토리 메서드를 가진 빈의 이름. 생성자로 만드는 빈이면 null. */
    String getFactoryBeanName();

    List<Class<?>> getArgumentTypes();
}
