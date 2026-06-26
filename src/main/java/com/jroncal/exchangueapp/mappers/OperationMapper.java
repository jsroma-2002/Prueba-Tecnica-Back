package com.jroncal.exchangueapp.mappers;

import com.jroncal.exchangueapp.dtos.OperationDTO;
import com.jroncal.exchangueapp.entity.Operation;

public class OperationMapper {

    static public Operation toEntity(OperationDTO dto) {
        return Operation.builder()
                .monedaOrigen(dto.getMonedaOrigen())
                .monedaDestino(dto.getMonedaDestino())
                .montoOrigen(dto.getMontoOrigen())
                .tipoCambio(dto.getTipoCambio())
                .estado(dto.getEstado())
                .build();
    }
}
