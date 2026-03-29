package com.example.LibraryManagementApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;

    public String addStudent(Student student) {
        int currAge = student.getAge();
        student.setAge(currAge*3);
        studentRepository.addStudent(student);
        return "Student added succesfully";
    }


    Student getStudent(int studentId)
    {
        return studentRepository.getStudent(studentId);
    }
    Student getById(int id)
    {
        return studentRepository.getById(id);
    }

    String deleteStudent(int id)
    {
         studentRepository.deleteStudent(id);
        return  "student deleted successfully ";
    }




    // 1- update age of student using id
    // 2-  get all students
    //3- all student based on name
    //- delete all stu with particular age

    String updateStudent(int id, int age)
    {
        Student stu=studentRepository.getStudent(id);
        stu.setAge()=age;
        studentRepository.add(stu);
        return "details uodated successfully";

    }

    List<Student> getAllStudent()
    {
        return studentRepository.getAllStudents();
    }
    List<Student> getAllStudentByName(String name )
    {
        return studentRepository.getAllStudentsByName();
    }

    String deleteStudentWithPartivularAge(int age)
    {
        studentRepository.deleteStudentWithPartivularAge(age);
        return "student with this particular age deleted successfully";

    }
}
