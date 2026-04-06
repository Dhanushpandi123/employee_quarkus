package com.employee.repository;

import com.employee.entity.EmployeeEntity;
import io.quarkus.mongodb.panache.PanacheMongoRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class EmployeeRepository implements PanacheMongoRepository<EmployeeEntity> {
}
