package com.uuk.dockerStudent_app.controller;

import com.uuk.dockerStudent_app.entity.Student;
import com.uuk.dockerStudent_app.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/all")
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.allStudents();
        if (students != null) {
            return new ResponseEntity<>(students, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @PostMapping
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student ) {
        Student saved = studentService.createStudent(student);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/id/{myId}")
    public ResponseEntity<Student> getStudentById(@PathVariable Integer myId) {
        Student student = studentService.studentById(myId);
        if (student == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(student, HttpStatus.OK);

    }

    @DeleteMapping("/id/{myId}")
    public ResponseEntity<Student> deleteStudentById(@PathVariable Integer myId) {
        try {
            studentService.deleteStudent(myId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

//    @PutMapping("/id/{myId}")
//    public ResponseEntity<Student> updateStudentById(@RequestBody Student student, @PathVariable Integer myId) {
//        Student student1 = studentService.studentById(myId);
//        if (student1 != null) {
//            student1.setName(student.getName());
//            student1.setAge(student.getAge());
//            studentService.saveNewStudent(student1);
//        } else {
//            throw new RuntimeException("student not found");
//        }
//       return new ResponseEntity<>(student1,HttpStatus.OK);
//    }

    @PutMapping("/id/{myId}")
    public ResponseEntity<Student> updateStudentById(@RequestBody Student student,@PathVariable Integer myId){
        try{
            Student updatedStudent = studentService.updateStudent(student, myId);
            return new ResponseEntity<>(updatedStudent,HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }


}


