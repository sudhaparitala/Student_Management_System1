package com.student.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.student.entity.AdminDetails;
import com.student.repository.AdminRepository;

@Component
public class AdminDAO 
{
	@Autowired
	AdminRepository adminRepository;
	public AdminDetails insertAdminDetails(AdminDetails adminDetails)
	{
		return adminRepository.save(adminDetails);
	}
	public List<AdminDetails> selectAllAdminDetails() 
	{
		List<AdminDetails> listofadmindetails= adminRepository.findAll();
		return listofadmindetails;
	}
	public AdminDetails selectAdminByUsingId(int adminid) 
	{
		Optional<AdminDetails> findById=adminRepository.findById(adminid);
		AdminDetails adminDetails=findById.get();
		return adminDetails;
	}
	public AdminDetails updateAdminDetails(AdminDetails adminDetails) 
	{
		//Updation
		/*To update the object with in the database we need to make use save()
		 * whatever the data sending to update with in the data base we need to send the
		 * PK with in the object if P.K already existed in the database save() will perform the
		 * Updation operation
		 * if P.K not present in database save() will perform insertion operation */
		return adminRepository.save(adminDetails);
	}
	public void deleteAdminDetailsByUsingById(int id) 
	{
		adminRepository.deleteById(id);
	}
	public List<AdminDetails> selectAdminDetailsByUsingRole(String role) 
	{
		return adminRepository.findByRoleOrAdminemailOrPassword(role);
	}
	public AdminDetails getAdminDetailsByUsingEmailidAndPassword(String emailid,String password)
	{
		return adminRepository.getByAdminemailidAndPassword(emailid, password);
	}
}
