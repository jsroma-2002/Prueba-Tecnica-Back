package com.jroncal.exchangueapp.dtos;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OperationDTO {

    @NotBlank(message = "monedaOrigen es obligatorio")
    @Size(min = 3, max = 3, message = "monedaOrigen debe tener 3 caracteres")
    private String monedaOrigen;

    @NotBlank(message = "monedaDestino es obligatorio")
    @Size(min = 3, max = 3, message = "monedaDestino debe tener 3 caracteres")
    private String monedaDestino;

    @NotNull(message = "montoOrigen es obligatorio")
    @Positive(message = "montoOrigen debe ser mayor a 0")
    private BigDecimal montoOrigen;

    @NotNull(message = "tipoCambio es obligatorio")
    @Positive(message = "tipoCambio debe ser mayor a 0")
    private BigDecimal tipoCambio;

    @NotBlank(message = "estado es obligatorio")
    private String estado;
}
