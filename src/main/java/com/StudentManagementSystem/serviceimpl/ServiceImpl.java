package com.StudentManagementSystem.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentManagementSystem.entity.Student;
import com.StudentManagementSystem.service.StudentService;

@Service
public class ServiceImpl implements StudentService{

	@Autowired
	com.StudentManagementSystem.repository.StudentRepository Studentrepository;
	
	@Override
	public List<Student> getAllStudents() {
		
		List<Student> list = Studentrepository.findAll();
		
		return list;
	}

	@Override
	public Student saveStudent(Student student) {
		return Studentrepository.save(student);
	}

	public Student getById(int id) {
		return Studentrepository.findById(id).get();
	}

	@Override
	public void deleteByI(int id) {
		
		Studentrepository.deleteById(id);
	}
}
