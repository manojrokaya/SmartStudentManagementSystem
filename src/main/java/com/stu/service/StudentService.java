package com.stu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.stu.model.Student;
import com.stu.repository.StudentRepository;

@Service
public class StudentService 
{
	@Autowired
	private StudentRepository studentRepository;


	public Student create(Student student) 
	{
		return studentRepository.save(student);
	}
	
	public Student update(Long id, Student updated) {
		Student existing = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
		existing.setName(updated.getName());
		existing.setRollNumber(updated.getRollNumber());
		existing.setEmail(updated.getEmail());
		existing.setPhone(updated.getPhone());
		existing.setCourse(updated.getCourse());
		existing.setAddress(updated.getAddress());
		return studentRepository.save(existing);
		}


		public void delete(Long id) 
		{
			studentRepository.deleteById(id);
		}
		
		public Student getById(Long id) 
		{
			return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
		}


		public List<Student> searchByName(String name) 
		{
			return studentRepository.findByNameContainingIgnoreCase(name);
		}


		public Page<Student> list(int page, int size, String sortBy) 
		{
			Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
			return studentRepository.findAll(pageable);
		}


		public Page<Student> search(String name, String roll, String course, int page, int size, String sortBy) 
		{
			Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
			return studentRepository.search(name, roll, course, pageable);
		}
}
