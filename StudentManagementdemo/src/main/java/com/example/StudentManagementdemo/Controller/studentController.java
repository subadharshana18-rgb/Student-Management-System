package com.example.StudentManagementdemo.Controller;

import com.example.StudentManagementdemo.Service.studentService;
import com.example.StudentManagementdemo.model.student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
        public class studentController{

     @Autowired
    studentService stdservice;

    @PostMapping("/student")

    public String AddStudent(@RequestParam ("id")int id ,@RequestParam("name") String name, @RequestParam("email")String email, @RequestParam("dept") String dept){

      stdservice.AddStudent(id,name,email,dept);
      return "Student Added Successfully";


    }
    @GetMapping("/student/search/{id}")
    public Optional<student> getStudentId(@PathVariable int id){
       return  stdservice.getStudentId(id);


    }
    @DeleteMapping("student/delete/{id}")
    public String deleteStudent(@PathVariable int id){
        stdservice.deleteStudent(id);
        return "Deleted Successfully";
    }
    @PutMapping("student/update/{id}")
    public student updateStudent(@PathVariable int id, @RequestBody student updateStudent){
        return stdservice.updateStudent(id,updateStudent);

    }

}
