package com.jroncal.exchangueapp.services;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.jroncal.exchangueapp.entity.Operation;
import com.jroncal.exchangueapp.repositories.OperationRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OperationService {

    private final OperationRepository operationRepository;
    private static final Set<String> VALID_STATES = Set.of("PENDIENTE", "EJECUTADA", "ANULADA");
    private static final Set<String> VALID_CURRENCY = Set.of("USD", "EUR", "PEN");

    @PersistenceContext
    private EntityManager entityManager;

    public OperationService(OperationRepository operationRepository) {
        this.operationRepository = operationRepository;
    }

    public List<Operation> getOperations(
            String estado) {

        if (estado != null && !estado.isEmpty()) {
            return operationRepository.findByEstado(estado);
        } else {
            return operationRepository.findAll();
        }
    }

    @Transactional
    public Operation saveOperation(Operation operation) {

        if (operation.getMonedaOrigen().equalsIgnoreCase(operation.getMonedaDestino())) {
            throw new IllegalArgumentException("monedaOrigen y monedaDestino deben ser distintas");
        }
        if (!VALID_STATES.contains(operation.getEstado())) {
            throw new IllegalArgumentException("Estado no válido: " + operation.getEstado());
        }
        if (!VALID_CURRENCY.contains(operation.getMonedaOrigen())) {
            throw new IllegalArgumentException("monedaOrigen no válida: " + operation.getMonedaOrigen());
        }
        if (!VALID_CURRENCY.contains(operation.getMonedaDestino())) {
            throw new IllegalArgumentException("monedaDestino no válida: " + operation.getMonedaDestino());
        }

        Operation saved = operationRepository.save(operation);

        entityManager.refresh(saved);

        return saved;
    }

    public Operation updateOperationStatus(Long id, String estado) {
        Operation operation = operationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Operation not found with id: " + id));

        if (operation.getEstado().equals("ANULADA")) {

            // No se permite cambiar el estado si ya está en ANULADA, devolver 400
            throw new IllegalArgumentException(
                    "La operación ya está en estado ANULADA y no se puede cambiar su estado.");
        }

        operation.setEstado(estado);

        return operationRepository.save(operation);
    }
}
