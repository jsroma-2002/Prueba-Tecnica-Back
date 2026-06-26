package com.jroncal.exchangueapp.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jroncal.exchangueapp.entity.Operation;

public interface OperationRepository extends JpaRepository<Operation, Long> {

    java.util.List<Operation> findByEstado(String estado);

}
