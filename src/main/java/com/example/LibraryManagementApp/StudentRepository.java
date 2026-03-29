package com.example.LibraryManagementApp;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class StudentRepository {

    Map<Integer, Student> studentDb = new HashMap<>();

    public void addStudent(Student student) {
        studentDb.put(student.getStudentId(),student);
    }


    Student getStudent(int id)
    {
        return studentDb.get(id);
    }
    Student getById(int id )
    {
        return studentDb.get(id);
    }
    void  deleteStudent(int id)
    {
        studentDb.remove(id);

    }

    List<Student> getAllStudents()
    {
        ArrayList<Student> students= new ArrayList<>();

        for(int key:studentDb.keySet())
        {
            students.add(studentDb.get(key));
        }

        return studentDb;
    }

    List<Student> getAllStudentsBYName(String name)
    {
        ArrayList<Student> students= new ArrayList<>();

        for(int key:studentDb.keySet())
        {
            if(studentDb.get(key).getName().equals(name))
            {
                students.add(studentDb.get(key));
            }
        }

        return studentDb;
    }

    void deleteStudentWithPartivularAge(int age)
    {
        for(int key:studentDb.keySet())
        {
            if(studentDb.get(key).getAge()==age)
            {
                students.remove(studentDb.get(key));
            }
        }
    }

}
