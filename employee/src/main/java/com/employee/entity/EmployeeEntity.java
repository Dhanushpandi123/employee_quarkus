package com.employee.entity;

import io.quarkus.mongodb.panache.PanacheMongoEntity;
import io.quarkus.mongodb.panache.common.MongoEntity;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@MongoEntity(collection = "employees")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeEntity extends PanacheMongoEntity {

    private String name;
    private Integer age;
    private String email;
}
