package com.EnitityClass;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="StudentDetails")
public class StudentEntityClass {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	//@Column(name="name")
	private String name;
//	@Column(name="rollNumber")
	private String rollNumber;
	//@Column(name="gender")
	private boolean gender;
	
	//@Column(name="age")
    private int age ;
	//@Column(name="course")
	private String course;
	//@Column(name="attendance")
	private String attendance;  
	
	//StudentDetails
	
	
	
	
	
}
