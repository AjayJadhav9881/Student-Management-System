package in.aj.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import in.aj.main.entity.Student;
import in.aj.main.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private StudentRepository studentRepository;
	
	@Override
	public Student insertStudentRecord(Student student) 
	{
		return studentRepository.save(student);
	}

	@Override
	public List<Student> getAllStudentsList() 
	{
		return studentRepository.findAll();
	}

	@Override
	public Optional<Student> getStudentsByTheirId(int id) 
	{	
		return studentRepository.findById(id);
	}

	@Override
	public Student updateStudentRecord(int id, Student student)
	{
		Student studentData = studentRepository.findById(id).orElse(null);
		
		if(studentData != null)
		{
			return studentRepository.save(student);		// if match then update if not present return null
		}
		else
		{
			throw new RuntimeException("Student not found of this id : "+id);
		}
	}

	@Override
	public void deleteStudent(int id) 
	{
		studentRepository.deleteById(id);
	}

}
