package com.jroncal.exchangueapp.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class StatusUpdateDTO {

    @NotBlank(message = "El estado no puede ser nulo ni vacío")
    private String estado;
}
