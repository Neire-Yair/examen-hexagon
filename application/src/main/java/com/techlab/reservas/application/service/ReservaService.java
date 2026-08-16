package com.techlab.reservas.application.service;

import com.techlab.reservas.application.dto.ReservaCommand;
import com.techlab.reservas.application.ports.ReservaUseCase;
import com.techlab.reservas.domain.enums.EstadoReserva;
import com.techlab.reservas.domain.model.Reserva;
import com.techlab.reservas.domain.ports.ReservaRepositoryPort;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class ReservaService implements ReservaUseCase {

    private final ReservaRepositoryPort repository;
    private final Clock clock;

    public ReservaService(ReservaRepositoryPort repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    @Override
    public Reserva crearReserva(ReservaCommand command) {
        LocalDateTime fechaActual = LocalDateTime.now(clock);

        if (repository.existeSuperposicion(command.codigoEquipo().trim().toUpperCase(),
                command.fechaInicio(), command.fechaFin())) {
            throw new IllegalStateException("Horario ocupado");
        }

        long futuras = repository.contarReservasFuturasActivas(command.solicitante().trim().toLowerCase(), fechaActual);
        if (futuras >= 3) {
            throw new IllegalStateException("Máximo 3 reservas futuras activas");
        }

        Reserva reserva = Reserva.crear(command.codigoEquipo(), command.solicitante(),
                command.fechaInicio(), command.fechaFin(), command.tarifaPorHora(), fechaActual);

        return repository.guardar(reserva);
    }

    @Override
    public Reserva consultarReserva(UUID id) {
        return repository.buscarPorId(id).orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada"));
    }

    @Override
    public List<Reserva> listarReservas(String codigoEquipo, String estado) {
        return repository.buscar(codigoEquipo,
                estado != null ? EstadoReserva.valueOf(estado) : null);
    }

    @Override
    public Reserva cancelarReserva(UUID id) {
        LocalDateTime fechaActual = LocalDateTime.now(clock);
        Reserva reserva = repository.buscarPorId(id).orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada"));
        reserva.cancelar(fechaActual);
        return repository.guardar(reserva);
    }
}
