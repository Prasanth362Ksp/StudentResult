package com.StudentMarkSheetController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.StudentMarkSheetEntity.StudentMarkSheetEntity;
import com.StudentMarkSheetService.StudentMarkSheetService;

@RestController
@RequestMapping("/api/marksheet")
public class StudentMarkSheetController {
	
	@Autowired
	private StudentMarkSheetService  sss;
	
	
	@PostMapping("/add")
	public   List<StudentMarkSheetEntity>  postMarks(@RequestBody   List<StudentMarkSheetEntity>  sme ) {
		
		return sss.postMarksService(sme);
		
	}
	@GetMapping("/get")
	public    List<StudentMarkSheetEntity>  getMarks() {
		
		return sss.getMarksService();
	}
	
	@PutMapping("/update/{id} ")
	public String  updaeMarks(StudentMarkSheetEntity sms , @PathVariable int id)
	{
		
		return sss.updaeMarksService(sms,id);
		
	}
	
	@DeleteMapping("/delete")
	public  String  deleteMarks(@RequestParam int id) {
		return sss.deleteMarks(id);
		
		}
	
		

	@GetMapping("/get")
	public String get() {
		return "hellow";
	}
	
}
