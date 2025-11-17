package com.StudentMarkSheetDao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.StudentMarkSheetEntity.StudentMarkSheetEntity;

@Repository
public interface StudentMarkSheetDao  extends JpaRepository<StudentMarkSheetEntity,Integer>{

}
