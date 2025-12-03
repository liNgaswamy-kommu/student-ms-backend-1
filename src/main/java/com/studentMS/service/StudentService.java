package com.studentMS.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.studentMS.entity.Student;
import com.studentMS.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {
	private final StudentRepository repo;

	public StudentService(StudentRepository repo) {
		this.repo = repo;
	}

	public List<Student> findAll() {
		return repo.findAll();
	}

	public Optional<Student> findById(Long id) {
		return repo.findById(id);
	}

	public Student save(Student s) {
		return repo.save(s);
	}

	public void deleteById(Long id) {
		repo.deleteById(id);
	}
}
