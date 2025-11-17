package com.DaoClass;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.EnitityClass.StudentEntityClass;
import com.GloblaException.AgeException;
import com.RepoPackage.StudentRepo;

@Repository
public class StudnetDaoClass {
	
	@Autowired
	private StudentRepo sr;
	public List<StudentEntityClass> postStuDetailstodao(List<StudentEntityClass> sec) throws AgeException {

	    // Create a list to hold only valid students (age >= 18)
	    List<StudentEntityClass> validStudents = new ArrayList<>();

	    for (StudentEntityClass s : sec) {
	        if (s.getAge() < 18) {
	            // Throw exception or you can log it (optional)
	            throw new AgeException("Age Exception found: " + s.getName() + " is under 18");
	        } else {
	            // Add valid students to the list
	            validStudents.add(s);
	        }
	    }

	    // Save only students who are 18 or older
	    return sr.saveAll(validStudents);
	}

//		
//		 List<StudentEntityClass> list = sec.stream().filter((x->x.getAge() > 18)).collect(Collectors.toList());
//		 
//		 
//		 List<StudentEntityClass> list2 = sec.stream().filter((x->x.getAge() < 18)).collect(Collectors.toList());
//
//			
//			if(!(list2.isEmpty()))
//			{
//				 sr.saveAll(list);
//
//				throw new AgeException("Age exception found");
//			}
//			
//				
//				 
//		
//		
//		 return "addedSuceessfuly";
//
//		
//		 }
			
		
				
			
				
				
				
				
				
				
				
						 
	 
	 
	 public List<StudentEntityClass>getStuDetailstodao() {
			
			return sr.findAll();
			
		}

	 public String updateStuDetailToDao(StudentEntityClass smx, int id) {
		 StudentEntityClass  sen =sr.findById(id).get();
		 
		 sen.setAge(smx.getAge());
		 sen.setName(smx.getName());
		 sen.setCourse(smx.getCourse());
		 
		 sr.save(sen);
		 
		return "Updated-Successfullyu";
	 }

	 public String DeleteStuDetailToDao(int id) {
		
		 
		  sr.deleteById(id);
		  
		  return "Deleted";
	 }

// 19 list save store and stream x 
}
