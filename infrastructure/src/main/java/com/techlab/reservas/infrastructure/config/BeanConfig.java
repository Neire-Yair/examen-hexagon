package com.techlab.reservas.infrastructure.config;

import com.techlab.reservas.application.ports.ReservaUseCase;
import com.techlab.reservas.application.service.ReservaService;
import com.techlab.reservas.domain.ports.ReservaRepositoryPort;
import com.techlab.reservas.infrastructure.adapter.ReservaRepositoryAdapter;
import com.techlab.reservas.infrastructure.persistence.repository.ReservaJpaRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class BeanConfig {
    @Bean
    public ReservaRepositoryPort reservaRepositoryPort(ReservaJpaRepository jpaRepository) {
        return new ReservaRepositoryAdapter(jpaRepository);
    }
    @Bean
    public ReservaUseCase reservaUseCase(ReservaRepositoryPort repository) {
        return new ReservaService(repository, Clock.systemDefaultZone());
    }
}
