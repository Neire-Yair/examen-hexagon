package com.techlab.reservas.infrastructure.controller;

import com.techlab.reservas.application.dto.ReservaCommand;
import com.techlab.reservas.application.ports.ReservaUseCase;
import com.techlab.reservas.domain.model.Reserva;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/reservas")
public class ReservaController {

    private final ReservaUseCase reservaUseCase;

    public ReservaController(ReservaUseCase reservaUseCase) {
        this.reservaUseCase = reservaUseCase;
    }

    @PostMapping
    public ResponseEntity<Reserva> crearReserva(@RequestBody ReservaCommand command) {
        Reserva reserva = reservaUseCase.crearReserva(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(reserva);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Reserva> consultarReserva(@PathVariable UUID id) {
        Reserva reserva = reservaUseCase.consultarReserva(id);
        return ResponseEntity.ok(reserva);
    }

    // 3. Listar reservas con filtros opcionales
    @GetMapping
    public ResponseEntity<List<Reserva>> listarReservas(
            @RequestParam(required = false) String codigoEquipo,
            @RequestParam(required = false) String estado) {
        List<Reserva> reservas = reservaUseCase.listarReservas(codigoEquipo, estado);
        return ResponseEntity.ok(reservas);
    }

    // 4. Cancelar reserva
    @PatchMapping("/{id}/cancelacion")
    public ResponseEntity<Reserva> cancelarReserva(@PathVariable UUID id) {
        Reserva reserva = reservaUseCase.cancelarReserva(id);
        return ResponseEntity.ok(reserva);
    }
}
