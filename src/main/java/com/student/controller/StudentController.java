package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.student.DAO.StudentDAO;
import com.student.entity.AdminDetails;
import com.student.entity.StudentDetails;


@Controller
public class StudentController
{
//	@RequestMapping("/registration")
//	@ResponseBody
//	public String studentRegistration(@RequestParam("sname") String name,@RequestParam("semailid") String emailid,@RequestParam("spassword")String password,@RequestParam("smobilenumber")long mobilenumber,@RequestParam("stream")String stream,@RequestParam("sgender")String gender,@RequestParam("spercentage")double percentage )
//	{
//		System.out.println("Student Name :"+name);
//		System.out.println("Student EmailId :"+emailid);
//		System.out.println("Student Password :"+password);
//		System.out.println("Student Mobile Number :"+mobilenumber);
//		System.out.println("Student Stream :"+stream);
//		System.out.println("Student Gender :"+gender);
//		System.out.println("Student Percentage :"+percentage);
//		return "<center><table border=1><tr><th>Student Name</th>"+"<th>Emailid</th><th>Password</th><th>Mobile Number</th></tr>"+"<tr><td>"+name+"</td><td>"+emailid+"</td><td>"+password+"</td><td>"+mobilenumber+"</td>"+"</table></center>";
//	}
	
	@Autowired
	StudentDAO studentDAO;
	@RequestMapping("/registrationpage")
	public String studentRegistrationPage()
	{
		return "StudentRegistration";
	}
	@RequestMapping("/registration")
	public String studentRegistration(StudentDetails studentDetails,Model model) 
	{
		System.out.println(studentDetails);
		StudentDetails insertedstudentdetails= studentDAO.insertStudentDetails(studentDetails);
		if (insertedstudentdetails.getStudentid()>0) 
		{
			return "redirect:/allstudentdetails";
		}
		else 
		{
			return null;
		}
	}
	@RequestMapping("/allstudentdetails")
	public String displayAllStudentDetails(Model model) 
	{
		List<StudentDetails>allStudentDetails=studentDAO.selectAllStudentDetails();
		model.addAttribute("allstudentdetails", allStudentDetails);
		return "DisplayStudentDetails";
	}
	@RequestMapping("/getstudentbyid")
	public String getStudentDetailsByUsingId(@RequestParam("stuid") int stuid,Model model) 
	{
		System.out.println(stuid);
		StudentDetails studentDetails=studentDAO.selectStudentByUsingId(stuid);
		System.out.println(studentDetails);
		model.addAttribute("studentByUsingId", studentDetails);
		return "UpdateStudentDetails";
	}
	@RequestMapping("/updatestudentdetails")
	public String updateStudentDetails(StudentDetails studentDetails) 
	{
		System.out.println(studentDetails);
		StudentDetails  updateStudentDetails=studentDAO.updateStudentDetails(studentDetails);
		System.out.println(updateStudentDetails);
		return "redirect:/allstudentdetails";
	}
	@RequestMapping("/deletestudentbyusingid")
	public String deleteStudentDetails(@RequestParam("id") int stuid) 
	{
		System.out.println(stuid);
		studentDAO.deleteStudentDetailsByUsingId(stuid);
		return "redirect:/allstudentdetails";
	}
}
