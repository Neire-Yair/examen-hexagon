package com.techlab.reservas.domain;

import com.techlab.reservas.domain.model.Reserva;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    @Test
    void crearReservaCorrecta() {
        LocalDateTime inicio = LocalDateTime.of(2026, 9, 10, 9, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 9, 10, 13, 0);
        LocalDateTime ahora = LocalDateTime.of(2026, 8, 14, 15, 0);

        Reserva reserva = Reserva.crear(
                "LAB-LAPTOP-01",
                "Ana Torres",
                inicio,
                fin,
                BigDecimal.valueOf(50),
                ahora
        );

        assertEquals(BigDecimal.valueOf(180.00).setScale(2), reserva.getCostoTotal());
        assertEquals("LAB-LAPTOP-01", reserva.getCodigoEquipo());
    }

    @Test
    void rechazarTarifaCero() {
        LocalDateTime inicio = LocalDateTime.of(2026, 9, 10, 9, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 9, 10, 10, 0);
        LocalDateTime ahora = LocalDateTime.of(2026, 8, 14, 15, 0);

        assertThrows(IllegalArgumentException.class, () ->
                Reserva.crear("CAM-01", "Luis", inicio, fin, BigDecimal.ZERO, ahora));
    }
}
