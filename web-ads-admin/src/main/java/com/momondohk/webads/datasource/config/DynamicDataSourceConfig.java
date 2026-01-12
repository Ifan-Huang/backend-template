package com.momondohk.webads.datasource.config;

import com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

/**
 * 配置多数据源
 */
@Configuration
public class DynamicDataSourceConfig {

    @Bean("webadsPayoutDataSource")
    @ConfigurationProperties("spring.datasource.druid.web-ads")
    public DataSource webadsPayoutDataSource() {
        return DruidDataSourceBuilder.create().build();
    }

    /**
     * 如果还有数据源,在这继续添加 DataSource Bean
     * */
    @Bean
    @Primary
    public DynamicDataSource dataSource(@Qualifier("webadsPayoutDataSource") DataSource webadsPayoutDataSource) {
        Map<Object, Object> targetDataSources = new HashMap<>(6);
        targetDataSources.put(DataSourceNames.WEBADS, webadsPayoutDataSource);
        return new DynamicDataSource(webadsPayoutDataSource, targetDataSources);
    }

}