package in.aj.main.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.aj.main.entity.Student;
import in.aj.main.service.StudentService;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class MyController {
	
	@Autowired
	private StudentService studentService;
	
	@PostMapping("/student")
	public ResponseEntity<Student> addStudent(@RequestBody Student student)
	{
		Student s1 = studentService.insertStudentRecord(student);	// storing this data to s1 or in student
		
		if(s1 != null)
		{
			return ResponseEntity.ok().body(s1);	
		}
		
		return ResponseEntity.notFound().build();
	}
	
	@GetMapping("/students")
	public ResponseEntity<List<Student>> getAllStudents()
	{
		List<Student> allStudents = studentService.getAllStudentsList();
		
		if(allStudents != null)
		{
			return ResponseEntity.ok().body(allStudents);	//sending response as all students list
		}
		return ResponseEntity.notFound().build();
		
	}
	
	@GetMapping("/student/{id}")
	public ResponseEntity<Optional<Student>> gettingStudentById(@PathVariable int id)
	{
		Optional<Student> optionalStudent= studentService.getStudentsByTheirId(id);		// getting optionalStudent from method so we will checking conditions
		
		if(optionalStudent.isPresent())
		{
			return ResponseEntity.ok().body(optionalStudent);	//sending student as a response
		}
		
		return ResponseEntity.noContent().build();
	}
	
	@PutMapping("/student/{id}")
	public ResponseEntity<Student> updateStudentRecord(@PathVariable int id, @RequestBody Student student)
	{
		 Student updatedStudent = studentService.updateStudentRecord(id, student);
		 
		 if(updatedStudent !=null)
		 {
			return  ResponseEntity.ok(updatedStudent);
		 }
		 else
		 {
			 return ResponseEntity.notFound().build();
		 }
	}
	
	@DeleteMapping("/student/{id}")
	public void deleteStudentRecord(@PathVariable int id)
	{ 
		studentService.deleteStudent(id);
		//return ResponseEntity.ok().body("Student Record deleted Successfully");
	}
}
