package com.stu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stu.model.Student;
import com.stu.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
public class StudentController 
{
	@Autowired
	private StudentService studentService;


	@PostMapping
	@PreAuthorize("hasAuthority('ROLE_ADMIN')")
	public ResponseEntity<Student> create(@RequestBody @Valid Student student) 
	{
		return ResponseEntity.ok(studentService.create(student));
	}


	@GetMapping("/{id}")
	public ResponseEntity<Student> getById(@PathVariable Long id) 
	{
		return ResponseEntity.ok(studentService.getById(id));
	}


	@GetMapping
	public ResponseEntity<Page<Student>> list(
	@RequestParam(defaultValue = "0") int page,
	@RequestParam(defaultValue = "10") int size,
	@RequestParam(defaultValue = "id") String sortBy)
	{
		return ResponseEntity.ok(studentService.list(page, size, sortBy));
	}
	
	@PutMapping("/{id}")
	@PreAuthorize("hasAuthority('ROLE_ADMIN')")
	public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody @Valid Student student) {
	return ResponseEntity.ok(studentService.update(id, student));
	}


	@DeleteMapping("/{id}")
	@PreAuthorize("hasAuthority('ROLE_ADMIN')")
	public ResponseEntity<String> delete(@PathVariable Long id) 
	{
		studentService.delete(id);
		return ResponseEntity.ok("Deleted");
	}


	@GetMapping("/search")
	public ResponseEntity<List<Student>> searchByName(@RequestParam String name) 
	{
		return ResponseEntity.ok(studentService.searchByName(name));
	}
	
	@GetMapping("/advanced-search")
	public ResponseEntity<Page<Student>> advancedSearch(
	@RequestParam(required = false) String name,
	@RequestParam(required = false) String roll,
	@RequestParam(required = false) String course,
	@RequestParam(defaultValue = "0") int page,
	@RequestParam(defaultValue = "10") int size,
	@RequestParam(defaultValue = "id") String sortBy) 
	{
		return ResponseEntity.ok(studentService.search(name, roll, course, page, size, sortBy));
	}
}
