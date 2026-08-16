package com.techlab.reservas.application.ports;

import com.techlab.reservas.application.dto.ReservaCommand;
import com.techlab.reservas.domain.model.Reserva;
import java.util.UUID;
import java.util.List;

public interface ReservaUseCase {
    Reserva crearReserva(ReservaCommand command);
    Reserva consultarReserva(UUID id);
    List<Reserva> listarReservas(String codigoEquipo, String estado);
    Reserva cancelarReserva(UUID id);
}
