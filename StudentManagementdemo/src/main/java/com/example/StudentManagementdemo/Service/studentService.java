package com.example.StudentManagementdemo.Service;

import com.example.StudentManagementdemo.Repository.studentRepo;
import com.example.StudentManagementdemo.model.student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class studentService {
    @Autowired
    studentRepo stdrepo;


    public void AddStudent(int id, String name, String email, String dept) {
       student std = new student(id,name,email,dept);
         stdrepo.save(std);

    }


    public Optional<student> getStudentId(int id) {
        return stdrepo.findById(id);
    }

    public void deleteStudent(int id) {
        Optional<student> std = stdrepo.findById(id);
        if(std.isEmpty()){
            throw new RuntimeException("student not found");
        }
        stdrepo.deleteById(id);
    }

    public student updateStudent(int id, student updateStudent) {

        Optional<student> std1 = stdrepo.findById(id);

        student existingStudent = std1.orElseThrow(
                () -> new RuntimeException("Student not found")
        );

        existingStudent.setName(updateStudent.getName());
        existingStudent.setEmail(updateStudent.getEmail());
        existingStudent.setDept(updateStudent.getDept());

        return stdrepo.save(existingStudent);
    }

    }

