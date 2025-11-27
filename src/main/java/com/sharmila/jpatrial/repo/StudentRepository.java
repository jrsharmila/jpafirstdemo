package com.sharmila.jpatrial.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sharmila.jpatrial.entities.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
