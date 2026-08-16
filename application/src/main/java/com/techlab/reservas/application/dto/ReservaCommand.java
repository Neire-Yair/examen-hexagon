package com.techlab.reservas.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ReservaCommand(
        String codigoEquipo,
        String solicitante,
        LocalDateTime fechaInicio,
        LocalDateTime fechaFin,
        BigDecimal tarifaPorHora
) {}
