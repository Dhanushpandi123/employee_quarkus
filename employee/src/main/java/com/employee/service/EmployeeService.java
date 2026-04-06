package com.employee.service;

import com.employee.dto.EmployeeDTO;
import com.employee.entity.EmployeeEntity;
import com.employee.repository.EmployeeRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;


import java.util.List;

@ApplicationScoped
@RequiredArgsConstructor
public class EmployeeService {


     private final EmployeeRepository repository;


    public EmployeeDTO create(EmployeeDTO dto) {

        EmployeeEntity entity = EmployeeEntity.builder()
                .name(dto.getName())
                .age(dto.getAge())
                .email(dto.getEmail())
                .build();

        repository.persist(entity);
        return toDTO(entity);
    }


    public List<EmployeeDTO> getAll() {
        return repository.listAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }
    public EmployeeDTO getById(String id) {
        EmployeeEntity entity = repository.findByIdOptional(new ObjectId(id))
                .orElseThrow(() -> new NotFoundException("Employee not found with id: " + id));
        return toDTO(entity);
    }


    public EmployeeDTO update(String id, EmployeeDTO dto) {
        EmployeeEntity entity = repository.findByIdOptional(new ObjectId(id))
                .orElseThrow(() -> new NotFoundException("Employee not found with id: " + id));

        entity.setName(dto.getName());
        entity.setAge(dto.getAge());
        entity.setEmail(dto.getEmail());

        repository.update(entity);
        return toDTO(entity);
    }


    public void delete(String id) {
        EmployeeEntity entity = repository.findByIdOptional(new ObjectId(id))
                .orElseThrow(() -> new NotFoundException("Employee not found with id: " + id));
        repository.delete(entity);
    }


    private EmployeeDTO toDTO(EmployeeEntity entity) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(entity.id.toHexString());
        dto.setName(entity.getName());
        dto.setAge(entity.getAge());
        dto.setEmail(entity.getEmail());
        return dto;
    }
}
