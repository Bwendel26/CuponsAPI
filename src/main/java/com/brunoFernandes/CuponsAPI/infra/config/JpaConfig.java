package com.brunoFernandes.CuponsAPI.infra.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.brunoFernandes.CuponsAPI.infra.persistence"
)
public class JpaConfig {
}
