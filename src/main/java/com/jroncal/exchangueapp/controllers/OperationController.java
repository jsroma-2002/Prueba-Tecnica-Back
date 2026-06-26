package com.jroncal.exchangueapp.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jroncal.exchangueapp.dtos.OperationDTO;
import com.jroncal.exchangueapp.dtos.StatusUpdateDTO;
import com.jroncal.exchangueapp.entity.Operation;
import com.jroncal.exchangueapp.mappers.OperationMapper;
import com.jroncal.exchangueapp.services.OperationService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api")
public class OperationController {

    private final OperationService operationService;

    public OperationController(OperationService operationService) {
        this.operationService = operationService;
    }

    @GetMapping("/fx/operaciones")
    public List<Operation> getOperations(@RequestParam(required = false) String state) {
        return operationService.getOperations(state);
    }

    @PostMapping("/fx/operaciones")
    public ResponseEntity<Operation> postOperation(@Valid @RequestBody OperationDTO operationDTO) {

        Operation created = operationService.saveOperation(OperationMapper.toEntity(operationDTO));

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @CrossOrigin(origins = "http://localhost:4200")
    @PatchMapping("/{id}/estado")
    public Operation updateOperationStatus(@PathVariable String id, @Valid @RequestBody StatusUpdateDTO body) {

        return operationService.updateOperationStatus(Long.parseLong(id), body.getEstado());
    }

}
