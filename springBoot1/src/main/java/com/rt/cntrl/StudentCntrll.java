package com.rt.cntrl;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.rt.entity.Student;
import com.rt.service.StudentService;

@RestController
public class StudentCntrll {

		@Autowired
		StudentService ss;
		
		@CrossOrigin("*")
		@PostMapping("/student")
		public String addStudent(@Valid @RequestBody Student sc) {
			ss.addStudent(sc);
			return "Ok.. Student Added...!";
			
		}
		
		@PutMapping("/student/update/{roll_no}")
		public String updateStudent(@Valid Student sc,@PathVariable int roll_no) {
			ss.updateStudent(sc,roll_no);
			return "Ok.. Student Updated...!";
			
		}
		
		@DeleteMapping("/student/delete/{roll_no}")
		public String deleteStudent(@PathVariable int roll_no) {
			ss.deleteStudent(roll_no);
			return "Ok.. Student deleted...!";
			
		}
		
		@GetMapping("/student/get/{roll_no}")
		public Student getStudent(@PathVariable int roll_no) {
			Student opt=ss.getStudent(roll_no);
			return opt;
		}
		
		@GetMapping("/student/getAll")
		public List<Student> getAllStudent() {
			List<Student> opt=ss.getAllStudent();
			return opt;
		}
		
		@GetMapping("/student/byName/{name}")
		public Student getByNameStudent(@PathVariable String name) {
			Student opt=ss.getByNameStudent(name);
			return opt;
		}
		
}
