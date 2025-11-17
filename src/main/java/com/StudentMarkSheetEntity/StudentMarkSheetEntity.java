package com.StudentMarkSheetEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="StudentMarksheet")
public class StudentMarkSheetEntity {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	private  String rollNumber;
	private  int sem1Theroy;
	private int sem1Practicals;
	private int sem2Practicals;
	private  int sem2Theroy;
	private int sem1Total;
	private int sem2Total;

}
