package com.RepoPackage;

import org.springframework.data.jpa.repository.JpaRepository;

import com.EnitityClass.StudentEntityClass;

public interface StudentRepo  extends JpaRepository<StudentEntityClass,Integer>{

}
