package com.studentMS.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.studentMS.entity.Student;
import com.studentMS.service.StudentService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*") // for dev: allow requests from React dev server
public class StudentController {
	private final StudentService service;

	public StudentController(StudentService service) {
		this.service = service;
	}

	@GetMapping("/")
	public List<Student> list() {
		return service.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Student> get(@PathVariable Long id) {
		return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/add")
	public ResponseEntity<Student> create(@RequestBody Student student) {
		Student saved = service.save(student);
		return ResponseEntity.created(URI.create("/api/students/" + saved.getId())).body(saved);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student student) {
		return service.findById(id).map(existing -> {
			student.setId(existing.getId());
			Student updated = service.save(student);
			return ResponseEntity.ok(updated);
		}).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
