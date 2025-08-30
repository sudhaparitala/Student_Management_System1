package com.student.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.student.entity.StudentDetails;
import com.student.repository.StudentRepository;
@Component
public class StudentDAO 
{
	@Autowired
	StudentRepository studentRepository;
	public StudentDetails insertStudentDetails(StudentDetails studentDetails)
	{
		StudentDetails details=studentRepository.save(studentDetails);
		return details;
	}
	public List<StudentDetails> selectAllStudentDetails() 
	{
		List<StudentDetails>listofstudentdetails=studentRepository.findAll();
		return listofstudentdetails;
	}
	public StudentDetails selectStudentByUsingId(int stuid) 
	{
		Optional<StudentDetails> findById= studentRepository.findById(stuid);
		StudentDetails studentDetails=findById.get();
		return studentDetails;
	}
	public StudentDetails updateStudentDetails(StudentDetails studentDetails)
	{
		return studentRepository.save(studentDetails);
	}
	public void deleteStudentDetailsByUsingId(int id)
	{
		studentRepository.deleteById(id);
	}
}
