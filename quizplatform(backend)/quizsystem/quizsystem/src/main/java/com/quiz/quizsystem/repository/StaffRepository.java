package com.quiz.quizsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.quiz.quizsystem.model.Student;
import com.quiz.quizsystem.model.User;

@Repository

// need to change the name of repository as student repository
public interface StaffRepository extends JpaRepository<Student, Long>{
	Student findByStudentname(String studentname);
	List<Student> findStudentsByStaffId(User staffId);
}
