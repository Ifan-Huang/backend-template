package com.momondohk.webads.datasource.config;

import java.lang.annotation.*;

/**
 * 多数据源注解
 * @author geYang
 * @date 2018-05-14
 */
@Documented
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.PACKAGE})
@Retention(RetentionPolicy.RUNTIME)
public @interface DataSource {
    String value() default DataSourceNames.WEBADS;
}