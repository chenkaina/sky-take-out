package com.sky.annotation;


import com.sky.enumeration.OperationType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自定义注解，用于标识某个方法需要自动填充公共字段
 */
@Target(ElementType.METHOD) // 这个注解是用于方法的
@Retention(RetentionPolicy.RUNTIME) // 这个注解是用来标识什么时候启动的，RUNTIME表示在运行时启动
public @interface AutoFill {
    // 数据库操作类型 UPDATE INSERT
    OperationType value();
}
