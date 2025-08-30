package com.student.controller;

import java.util.List;

import javax.jws.WebParam.Mode;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.student.DAO.AdminDAO;
import com.student.entity.AdminDetails;

@Controller
public class AdminController
{
	@Autowired
	AdminDAO adminDAO;
	@RequestMapping("/adminregistrationpage")
	public String adminRegistrationPage() 
	{
		return "AdminRegistration";
	}
	@RequestMapping("/adminregistration")
	public String adminRegistration(AdminDetails adminDetails,Model model) 
	{
		System.out.println(adminDetails);
		AdminDetails insertedadmindetails= adminDAO.insertAdminDetails(adminDetails);
		if (insertedadmindetails.getId()>0) 
		{
			return "redirect:/alladmindetails";
		}
		else 
		{
			return null;
		}
	}
	@RequestMapping("/alladmindetails")
	public String displayAllAdminDetails(Model model) 
	{
		List<AdminDetails>allAdminDetails=adminDAO.selectAllAdminDetails();
		model.addAttribute("alladmindetails", allAdminDetails);
		return "DisplayAdminDetails";
	}
	@RequestMapping("/getadminbyid")
	public String getAdminDetailsByUsingId(@RequestParam("adminid") int adminid,Model model) 
	{
		System.out.println(adminid);
		AdminDetails adminDetails=adminDAO.selectAdminByUsingId(adminid);
		System.out.println(adminDetails);
		model.addAttribute("adminByUsingId", adminDetails);
		return "UpdateAdminDetails";
	}
	
	@RequestMapping("/updateadmindetails")
	public String updateAdminDetails(AdminDetails adminDetails) 
	{
		System.out.println(adminDetails);
		AdminDetails  updateAdminDetails=adminDAO.updateAdminDetails(adminDetails);
		System.out.println(updateAdminDetails);
		return "redirect:/alladmindetails";
	}
	@RequestMapping("/deleteadminbyusingid")
	public String deleteAdminDetails(@RequestParam("id") int adminid) 
	{
		System.out.println(adminid);
		adminDAO.deleteAdminDetailsByUsingById(adminid);
		return "redirect:/alladmindetails";
	}
	@RequestMapping("/filterData")
	public String filterAdminByUsingRole(@RequestParam("adminrole") String role,Model model)
	{
		List<AdminDetails>usingRole= adminDAO.selectAdminDetailsByUsingRole(role);
		model.addAttribute("alladmindetails", usingRole);
		System.out.println(usingRole);
		return "DisplayAdminDetails";
	}
	@RequestMapping("/adminlogin")
	public String adminLogin(@RequestParam("emailid") String emailid,@RequestParam("password") String password,Model model) 
	{
		AdminDetails adminlogin=adminDAO.getAdminDetailsByUsingEmailidAndPassword(emailid, password);
		if (adminlogin!=null)
		{
			return "redirect:/alladmindetails";
		} 
		else 
		{
			model.addAttribute("msg","Invalid Emailid And Password");
			return "index";
		}
		
	}
}
