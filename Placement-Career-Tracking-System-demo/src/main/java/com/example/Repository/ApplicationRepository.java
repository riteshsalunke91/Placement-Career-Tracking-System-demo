package com.example.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Model.Application;

// import java.util.List;

// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;

// import com.example.Placement.Career.Tracking.System_demo.Application;

// @Repository
// public interface ApplicationRepository 
//         extends JpaRepository<Application, Long> {

//     List<Application> findByStudentId(Long studentId);
// }

@Repository
public interface ApplicationRepository
        extends JpaRepository<Application, Long> {

    List<Application> findByStudentId(Long studentId);
}