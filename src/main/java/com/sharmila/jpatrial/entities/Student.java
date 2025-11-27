package com.sharmila.jpatrial.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity // 1. Tells Hibernate to make a table out of this class
public class Student {

    @Id // 2. Marks this field as the Primary Key
    private Long id;
    private String name;
    private String testscore;

    // Constructors
    public Student() {
    }

    public Student(String name, String testscore) {
        this.name = name;
        this.testscore = testscore;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
   
	public String getTestscore() {
		return testscore;
	}

	public void setTestscore(String testscore) {
		this.testscore = testscore;
	}
}