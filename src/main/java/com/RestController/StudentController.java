package com.RestController;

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

import com.EnitityClass.StudentEntityClass;
import com.GloblaException.AgeException;
import com.SerViceClass.StudentService;

@RestController
@RequestMapping("/studentDetails")
public class StudentController {
	
	@Autowired
	private StudentService ss;
	
	
	
	// post 
	
	@PostMapping("/add") 
	public List<StudentEntityClass> postStuDetails(@RequestBody List<StudentEntityClass>  ls) throws AgeException {
		
		
		return ss.postStuDetailstoSer(ls);
	}
	
	//String SdUrl ="http://localhost:8095/studentDetails/get";
	@GetMapping("/get")
	public List<StudentEntityClass>  postStuDetails() {
		
		
		return ss.getStuDetailstoSer();
	}
	
	@PutMapping("/Update/{id}")
	public String updateStuDetails( @RequestBody StudentEntityClass smx  ,@PathVariable int id) {
		
		return ss.updateStuDetailToService(smx,id);

	}
	
	@DeleteMapping("/delete")
public String updateStuDetails(@RequestParam int id) {
		
		return ss.DeleteStuDetailToService(id);

	}
	
	
	

}
