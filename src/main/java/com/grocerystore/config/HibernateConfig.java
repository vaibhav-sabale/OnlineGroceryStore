package com.grocerystore.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan(basePackages = "com.grocerystore.model")
@EnableJpaRepositories(basePackages = "com.grocerystore.dao")
public class HibernateConfig {
}


