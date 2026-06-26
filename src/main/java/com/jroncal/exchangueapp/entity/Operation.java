package com.jroncal.exchangueapp.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "fx_operacion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "moneda_origen", length = 3, nullable = false)
    private String monedaOrigen;

    @Column(name = "moneda_destino", length = 3, nullable = false)
    private String monedaDestino;

    @Column(name = "monto_origen", precision = 18, scale = 4, nullable = false)
    private BigDecimal montoOrigen;

    @Column(name = "tipo_cambio", precision = 10, scale = 6, nullable = false)
    private BigDecimal tipoCambio;

    /**
     * Campo calculado por PostgreSQL:
     * GENERATED ALWAYS AS (monto_origen * tipo_cambio) STORED
     *
     * No se debe enviar en INSERT ni UPDATE.
     */
    @Column(name = "monto_destino", precision = 18, scale = 4, insertable = false, updatable = false)
    private BigDecimal montoDestino;

    @Column(name = "fecha_operacion", nullable = false, insertable = false)
    private LocalDate fechaOperacion;

    @Column(name = "estado", length = 20, nullable = false)
    private String estado;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
