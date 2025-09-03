package com.example.student_library_management_system.controller;

import com.example.student_library_management_system.model.Student;
import com.example.student_library_management_system.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student/apis")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/save")
    public String saveStudent(@RequestBody Student student){
        String response = studentService.saveStudent(student);
        return response;
    }

    @GetMapping("/findall")
    public List<Student> findAllStudents(){
        try {
            List<Student> studentList = studentService.getAllStudent();
            return studentList;
        }catch (Exception e){
            System.out.println("Exception occurred : "+e.getMessage());
            return null;
        }
    }

    @GetMapping("/findByPage")
    public List<Student> getAllStudentByPagination(@RequestParam int pageNo, @RequestParam int pageSize){
        List<Student> studentList = studentService.getStudentByPagination(pageNo,pageSize);
        return studentList;
    }

    @GetMapping("/findByEmail")
    public Student getStudentByEmail(@RequestParam String email){
        Student studentList = studentService.getStudentByEmail(email);
        return studentList;
    }

    @GetMapping("/findByDept")
    public List<Student> getStudentByDept(@RequestParam String dept){
        List<Student> studentList = studentService.getStudentByDept(dept);
        return studentList;
    }

}
