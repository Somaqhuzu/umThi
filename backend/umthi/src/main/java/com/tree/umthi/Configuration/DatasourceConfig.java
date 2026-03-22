package com.tree.umthi.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.zaxxer.hikari.HikariDataSource;

@Configuration
public class DatasourceConfig{
@Bean
public HikariDataSource dataSource() {
    HikariDataSource dataSource = new HikariDataSource();
    dataSource.setJdbcUrl("jdbc:postgresql://127.0.0.1:5432/umthi");
    dataSource.setUsername("umthi_admin");
    dataSource.setPassword("12345678");
    dataSource.setDriverClassName("org.postgresql.Driver");
    dataSource.setMaximumPoolSize(1);
    //dataSource.close();
    return dataSource;
    } 
}
