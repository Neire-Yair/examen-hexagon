package com.techlab.reservas.infrastructure.adapter;

import com.techlab.reservas.domain.enums.EstadoReserva;
import com.techlab.reservas.domain.model.Reserva;
import com.techlab.reservas.domain.ports.ReservaRepositoryPort;
import com.techlab.reservas.infrastructure.persistence.entity.ReservaEntity;
import com.techlab.reservas.infrastructure.persistence.repository.ReservaJpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class ReservaRepositoryAdapter implements ReservaRepositoryPort {
    private final ReservaJpaRepository jpaRepository;

    public ReservaRepositoryAdapter(ReservaJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Reserva guardar(Reserva reserva) {
        ReservaEntity entity = mapToEntity(reserva);
        ReservaEntity saved = jpaRepository.save(entity);
        return mapToDomain(saved);
    }


    @Override
    public Optional<Reserva> buscarPorId(UUID id) {
        return jpaRepository.findById(id).map(this::mapToDomain);
    }

    @Override
    public List<Reserva> buscar(String codigoEquipo, EstadoReserva estado) {
        if (codigoEquipo != null && estado != null) {
            return jpaRepository.findByCodigoEquipoAndEstado(codigoEquipo, estado)
                    .stream().map(this::mapToDomain).collect(Collectors.toList());
        }
        return jpaRepository.findAll().stream().map(this::mapToDomain).collect(Collectors.toList());
    }

    @Override
    public boolean existeSuperposicion(String codigoEquipo, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        return jpaRepository.existeSuperposicion(codigoEquipo, fechaInicio, fechaFin);
    }

    @Override
    public long contarReservasFuturasActivas(String solicitante, LocalDateTime fechaActual) {
        return jpaRepository.contarReservasFuturasActivas(solicitante, fechaActual);
    }
    // Mapeo entre dominio y entidad
    private ReservaEntity mapToEntity(Reserva reserva) {
        ReservaEntity entity = new ReservaEntity();
        entity.setId(reserva.getId());
        entity.setCodigoEquipo(reserva.getCodigoEquipo());
        entity.setSolicitante(reserva.getSolicitante());
        entity.setFechaInicio(reserva.getFechaInicio());
        entity.setFechaFin(reserva.getFechaFin());
        entity.setTarifaPorHora(reserva.getTarifaPorHora());
        entity.setCostoTotal(reserva.getCostoTotal());
        entity.setEstado(reserva.getEstado());
        entity.setFechaCreacion(reserva.getFechaCreacion());
        return entity;
    }

    private Reserva mapToDomain(ReservaEntity entity) {
        return Reserva.crear(
                entity.getCodigoEquipo(),
                entity.getSolicitante(),
                entity.getFechaInicio(),
                entity.getFechaFin(),
                entity.getTarifaPorHora(),
                entity.getFechaCreacion()
        );
    }
}
