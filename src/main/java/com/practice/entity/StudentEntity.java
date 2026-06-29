package com.practice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "students")
public class StudentEntity {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    Integer id;

    @Column(name="student_name")
    String name;

    @JoinColumn(name="dept_id")
    @OneToOne(cascade = CascadeType.ALL)
    DepartmentEntity department;
}
