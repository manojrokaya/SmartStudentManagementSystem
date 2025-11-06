package com.stu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.stu.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long>
{
	List<Student> findByRollNumberContainingIgnoreCase(String rollNumber);


	Page<Student> findAll(Pageable pageable);


	@Query("SELECT s FROM Student s WHERE " +
	"(:name IS NULL OR LOWER(s.name) LIKE CONCAT('%',LOWER(:name),'%')) AND " +
	"(:roll IS NULL OR LOWER(s.rollNumber) LIKE CONCAT('%',LOWER(:roll),'%')) AND " +
	"(:course IS NULL OR LOWER(s.course) LIKE CONCAT('%',LOWER(:course),'%'))")
	Page<Student> search(@Param("name") String name, @Param("roll") String roll, @Param("course") String course, Pageable pageable);


	List<Student> findByNameContainingIgnoreCase(String name);
	
}
