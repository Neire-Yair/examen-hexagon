package com.techlab.reservas.infrastructure;

import com.techlab.reservas.infrastructure.controller.ReservaController;
import com.techlab.reservas.application.ports.ReservaUseCase;
import com.techlab.reservas.domain.model.Reserva;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class ReservaControllerUnitTest {

    @Test
    void listarReservasDevuelveListaVacia() {
        // Mock del caso de uso
        ReservaUseCase useCaseMock = mock(ReservaUseCase.class);
        when(useCaseMock.listarReservas(null, null)).thenReturn(Collections.emptyList());

        // Controlador con el mock
        ReservaController controller = new ReservaController(useCaseMock);

        // Llamada directa al método
        var response = controller.listarReservas(null, null);

        assertEquals(200, response.getStatusCodeValue());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    void consultarReservaDevuelveReserva() {
        ReservaUseCase useCaseMock = mock(ReservaUseCase.class);
        Reserva reserva = mock(Reserva.class);
        UUID id = UUID.randomUUID();

        when(useCaseMock.consultarReserva(id)).thenReturn(reserva);

        ReservaController controller = new ReservaController(useCaseMock);

        var response = controller.consultarReserva(id);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(reserva, response.getBody());
    }
}
