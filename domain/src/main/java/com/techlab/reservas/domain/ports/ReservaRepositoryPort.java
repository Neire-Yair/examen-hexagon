package com.techlab.reservas.domain.ports;

import com.techlab.reservas.domain.model.Reserva;
import com.techlab.reservas.domain.enums.EstadoReserva;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReservaRepositoryPort {
    Reserva guardar(Reserva reserva);
    Optional<Reserva> buscarPorId(UUID id);
    List<Reserva> buscar(String codigoEquipo, EstadoReserva estado);
    boolean existeSuperposicion(String codigoEquipo, LocalDateTime fechaInicio, LocalDateTime fechaFin);
    long contarReservasFuturasActivas(String solicitante, LocalDateTime fechaActual);

}
