package com.rt.service;

import java.util.Optional;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rt.Repository.StudentRepository;
import com.rt.entity.Student;

@Service
public class StudentService {
	
	@Autowired
	StudentRepository stdRepo;
	
	public void addStudent(Student sc) {
		stdRepo.save(sc);
	}
	
	public String updateStudent(Student sc,long roll_no) {
		
		Optional<Student> opt=stdRepo.findById(roll_no);
		
		if(!opt.isPresent()) {
			return null;
		}
		Student st=opt.get();
		st.setRoll_no(roll_no);
		st.setName(sc.getName());
		st.setAddress(sc.getAddress());
		st.setCourse(sc.getCourse());
		
		stdRepo.save(sc);
		
		return "Student Updated";
	}

	public void deleteStudent(@Valid int roll_no) {
		stdRepo.deleteById((long) roll_no);
		
	}

	public Student getStudent(int roll_no) {
		Optional<Student> opt=stdRepo.findById((long) roll_no);
		
		
		if(!opt.isPresent()) {
			return null;
		}
		return opt.get();
		
	}

	public java.util.List<Student> getAllStudent() {
		java.util.List<Student> list=stdRepo.findAll();
		return list;
	}

	public Student getByNameStudent(String name) {
		Optional<Student> opt=stdRepo.findByName(name);
		return opt.get();
	}
}
