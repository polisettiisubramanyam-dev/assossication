package com.practice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="department")
public class DepartmentEntity {

    @Id
    @Column(name="dept_id")
    Integer id;

    @Column(name="dept_name")
    String name;

    @OneToOne(mappedBy = "department")
    @JsonIgnore
    StudentEntity student;
}
