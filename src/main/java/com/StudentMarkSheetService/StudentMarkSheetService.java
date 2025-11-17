package com.StudentMarkSheetService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentMarkSheetDao.StudentMarkSheetDao;
import com.StudentMarkSheetEntity.StudentMarkSheetEntity;

@Service
public class StudentMarkSheetService {
	
	@Autowired
	StudentMarkSheetDao ssd;
	public List<StudentMarkSheetEntity> postMarksService(List<StudentMarkSheetEntity> sme) {
	    
	    for (StudentMarkSheetEntity pos : sme) {
	        // Calculate totals
	        int sum1Total = pos.getSem1Theroy() + pos.getSem1Practicals();
	        int sum2Total = pos.getSem2Theroy() + pos.getSem2Practicals();
	        
	        pos.setSem1Total(sum1Total);
	        pos.setSem2Total(sum2Total);
	    }
	    
	    // Save all objects with totals set
	    return ssd.saveAll(sme);
	}

	public List<StudentMarkSheetEntity> getMarksService() {
		// TODO Auto-generated method stub
		return ssd.findAll();
	}

	public String updaeMarksService(StudentMarkSheetEntity sms, int id) {
		                     
		
		StudentMarkSheetEntity sm =ssd.findById(null).get();
		
		return "Updated";
	}

	public String deleteMarks(int id) {
		// TODO Auto-generated method stub
		return null;
	}
	
	

}
