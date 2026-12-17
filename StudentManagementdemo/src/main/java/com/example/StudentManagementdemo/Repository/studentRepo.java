package com.example.StudentManagementdemo.Repository;


import com.example.StudentManagementdemo.model.student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface studentRepo extends JpaRepository <student,Integer>{
}
