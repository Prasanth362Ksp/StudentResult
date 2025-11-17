package com.SerViceClass;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DaoClass.StudnetDaoClass;
import com.EnitityClass.StudentEntityClass;
import com.GloblaException.AgeException;

@Service 
public class StudentService {
	
	 @Autowired
	private  StudnetDaoClass sdc;
	 
	
	public List<StudentEntityClass>  postStuDetailstoSer(List<StudentEntityClass> ls) throws AgeException {
		
		return sdc.postStuDetailstodao(ls);
		
	}
public List<StudentEntityClass>getStuDetailstoSer() {
		
		return sdc.getStuDetailstodao();
		
	}
public String updateStuDetailToService(StudentEntityClass smx, int id) {
	return sdc.updateStuDetailToDao(smx,id) ;
}
public String DeleteStuDetailToService(int id) {
	return  sdc.DeleteStuDetailToDao(id);
}
	
}
