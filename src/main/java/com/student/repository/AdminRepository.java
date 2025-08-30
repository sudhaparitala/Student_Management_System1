package com.student.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.student.entity.AdminDetails;

public interface AdminRepository extends JpaRepository<AdminDetails, Integer>
{
	List<AdminDetails> readByRole(String role);
	/*select * from aminDetails where emailid=? and password=/*/
	AdminDetails getByAdminemailidAndPassword(String emailid,String password);
	
	@Query("select admin from AdminDetails admin where admin.adminemailid=?1 or admin.role=?1 or admin.password=?1")
	List<AdminDetails>findByRoleOrAdminemailOrPassword(String filter);
}
