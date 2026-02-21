package com.example.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Model.Student;
import com.example.Repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository){
        this.repository = repository;
    }

    public Student save(Student student){
        return repository.save(student);
    }

    public List<Student> getAll(){
        return repository.findAll();
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
}


