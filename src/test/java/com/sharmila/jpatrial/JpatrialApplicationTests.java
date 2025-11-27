package com.sharmila.jpatrial;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.sharmila.jpatrial.entities.Student;
import com.sharmila.jpatrial.repo.StudentRepository;

@SpringBootTest
class JpatrialApplicationTests {
	
	
	@Autowired
    private StudentRepository studentRepository;

	@Test
	void testStudent() {
		
		 Student newStudent = new Student();
		 newStudent.setId(100l);
		 newStudent.setName("Sharmila");
		 newStudent.setEmail("jrsharmila@gmail.com");
		 studentRepository.save(newStudent);
		 
		 Student savedStudent = (Student)studentRepository.findById(100l).get();
		 
		 assertThat(savedStudent.getId()).isNotNull();
		 
	}

}
