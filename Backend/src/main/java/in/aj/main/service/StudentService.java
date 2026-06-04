package in.aj.main.service;

import java.util.List;
import java.util.Optional;

import in.aj.main.entity.Student;

public interface StudentService {
	
	public Student insertStudentRecord(Student student);
	
	public List<Student> getAllStudentsList();
	
	public Optional<Student> getStudentsByTheirId(int id);
	
	public Student updateStudentRecord(int id, Student student);
	
	public void deleteStudent(int id);

}
