package com.techlab.reservas.application;

import com.techlab.reservas.application.dto.ReservaCommand;
import com.techlab.reservas.application.service.ReservaService;
import com.techlab.reservas.domain.model.Reserva;
import com.techlab.reservas.domain.ports.ReservaRepositoryPort;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ReservaServiceTest {

    @Test
    void cancelarReservaCorrecta() {
        ReservaRepositoryPort repo = mock(ReservaRepositoryPort.class);
        Clock clock = Clock.fixed(LocalDateTime.of(2026, 8, 14, 15, 0).atZone(ZoneId.systemDefault()).toInstant(), ZoneId.systemDefault());

        ReservaService service = new ReservaService(repo, clock);

        Reserva reserva = Reserva.crear("CAM-01", "Pedro",
                LocalDateTime.of(2026, 8, 20, 10, 0),
                LocalDateTime.of(2026, 8, 20, 12, 0),
                BigDecimal.valueOf(40),
                LocalDateTime.of(2026, 8, 14, 15, 0));

        when(repo.buscarPorId(reserva.getId())).thenReturn(Optional.of(reserva));
        when(repo.guardar(reserva)).thenReturn(reserva);

        Reserva cancelada = service.cancelarReserva(reserva.getId());

        assertEquals("CANCELADA", cancelada.getEstado().name());
    }
}
