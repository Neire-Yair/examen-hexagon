package com.techlab.reservas.domain.model;

import com.techlab.reservas.domain.enums.EstadoReserva;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

public class Reserva {
    private UUID id;
    private String codigoEquipo;
    private String solicitante;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private BigDecimal tarifaPorHora;
    private BigDecimal costoTotal;
    private EstadoReserva estado;
    private LocalDateTime fechaCreacion;

    public Reserva(String codigoEquipo, String solicitante,
                   LocalDateTime fechaInicio, LocalDateTime fechaFin,
                   BigDecimal tarifaPorHora, LocalDateTime fechaActual) {

        validarDatos(codigoEquipo, solicitante, fechaInicio, fechaFin, tarifaPorHora, fechaActual);

        this.id = UUID.randomUUID();
        this.codigoEquipo = codigoEquipo.trim().toUpperCase();
        this.solicitante = solicitante.trim();
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.tarifaPorHora = tarifaPorHora;
        this.estado = EstadoReserva.ACTIVA;
        this.fechaCreacion = fechaActual;
        this.costoTotal = calcularCostoTotal();
    }

    public static Reserva crear(String codigoEquipo, String solicitante,
                                LocalDateTime fechaInicio, LocalDateTime fechaFin,
                                BigDecimal tarifaPorHora, LocalDateTime fechaActual) {
        return new Reserva(codigoEquipo, solicitante, fechaInicio, fechaFin, tarifaPorHora, fechaActual);
    }

    private void validarDatos(String codigoEquipo, String solicitante,
                              LocalDateTime inicio, LocalDateTime fin,
                              BigDecimal tarifa, LocalDateTime fechaActual) {
        if (codigoEquipo == null || codigoEquipo.trim().isEmpty())
            throw new IllegalArgumentException("Código del equipo obligatorio");
        if (solicitante == null || solicitante.trim().isEmpty())
            throw new IllegalArgumentException("Solicitante obligatorio");
        if (inicio.isAfter(fin))
            throw new IllegalArgumentException("Inicio debe ser antes que fin");

        long minutos = Duration.between(inicio, fin).toMinutes();
        if (minutos < 60 || minutos > 480)
            throw new IllegalArgumentException("Duración entre 1 y 8 horas");

        if (tarifa.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Tarifa debe ser mayor que cero");

        if (Duration.between(fechaActual, inicio).toHours() < 2)
            throw new IllegalArgumentException("Debe reservarse con 2h de anticipación");
        if (Duration.between(fechaActual, inicio).toDays() > 30)
            throw new IllegalArgumentException("No más de 30 días de anticipación");

        if (inicio.getDayOfWeek() == DayOfWeek.SUNDAY)
            throw new IllegalArgumentException("No se reservan domingos");
        if (inicio.getHour() < 8 || fin.getHour() > 20)
            throw new IllegalArgumentException("Horario entre 08:00 y 20:00");
        if (inicio.getMinute() % 30 != 0 || fin.getMinute() % 30 != 0)
            throw new IllegalArgumentException("Minutos deben ser 00 o 30");
    }

    private BigDecimal calcularCostoTotal() {
        long bloques30min = Duration.between(fechaInicio, fechaFin).toMinutes() / 30;
        BigDecimal horas = BigDecimal.valueOf(bloques30min).divide(BigDecimal.valueOf(2));
        BigDecimal costoBase = tarifaPorHora.multiply(horas);

        if (fechaInicio.getDayOfWeek() == DayOfWeek.SATURDAY)
            costoBase = costoBase.multiply(BigDecimal.valueOf(1.20));

        if (codigoEquipo.startsWith("LAB-"))
            costoBase = costoBase.multiply(BigDecimal.valueOf(0.90));

        return costoBase.setScale(2, RoundingMode.HALF_UP);
    }

    public void cancelar(LocalDateTime fechaActual) {
        if (estado != EstadoReserva.ACTIVA)
            throw new IllegalStateException("Solo reservas activas");
        if (Duration.between(fechaActual, fechaInicio).toHours() < 2)
            throw new IllegalStateException("Cancelación mínimo 2h antes");
        this.estado = EstadoReserva.CANCELADA;
    }

    // Getters
    public UUID getId() { return id; }
    public String getCodigoEquipo() { return codigoEquipo; }
    public String getSolicitante() { return solicitante; }
    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public LocalDateTime getFechaFin() { return fechaFin; }
    public BigDecimal getTarifaPorHora() { return tarifaPorHora; }
    public BigDecimal getCostoTotal() { return costoTotal; }
    public EstadoReserva getEstado() { return estado; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }


}
