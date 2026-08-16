package com.techlab.reservas.infrastructure.persistence.repository;

import com.techlab.reservas.infrastructure.persistence.entity.ReservaEntity;
import com.techlab.reservas.domain.enums.EstadoReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface ReservaJpaRepository extends JpaRepository<ReservaEntity, UUID> {

    List<ReservaEntity> findByCodigoEquipoAndEstado(String codigoEquipo, EstadoReserva estado);

    @Query("SELECT CASE WHEN COUNT(r) > 0 THEN true ELSE false END " +
            "FROM ReservaEntity r " +
            "WHERE r.codigoEquipo = :codigoEquipo " +
            "AND r.estado = 'ACTIVA' " +
            "AND (:fechaInicio < r.fechaFin AND :fechaFin > r.fechaInicio)")
    boolean existeSuperposicion(String codigoEquipo, LocalDateTime fechaInicio, LocalDateTime fechaFin);

    @Query("SELECT COUNT(r) FROM ReservaEntity r " +
            "WHERE LOWER(r.solicitante) = LOWER(:solicitante) " +
            "AND r.estado = 'ACTIVA' " +
            "AND r.fechaInicio > :fechaActual")
    long contarReservasFuturasActivas(String solicitante, LocalDateTime fechaActual);
}
