package com.uuk.dockerStudent_app.service;

import com.uuk.dockerStudent_app.dto.StudentRequestDTO;
import com.uuk.dockerStudent_app.entity.Student;
import com.uuk.dockerStudent_app.repo.StudentRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class StudentService {


    @Autowired
    private StudentRepo studentRepo;


     public List<Student> allStudents(){
        return studentRepo.findAll();
     }

    public Student studentById(Integer myId){
         return studentRepo.findById(myId).orElse(null);
    }

     public Student createStudent(@Valid Student student){
         return studentRepo.save(student);
     }

     public void deleteStudent(Integer myId){
         if (studentRepo.existsById(myId)){
             studentRepo.deleteById(myId);
         }else {
             throw new RuntimeException("student id not found");
         }
     }

     public Student updateStudent(Student student,Integer myId){
         Student existingStudent = studentRepo.findById(myId).orElse(null);
         if (existingStudent!=null){
             existingStudent.setName(student.getName());
             existingStudent.setAge(student.getAge());
            return studentRepo.save(existingStudent);
         }
         throw new RuntimeException("student not found");
     }


}
