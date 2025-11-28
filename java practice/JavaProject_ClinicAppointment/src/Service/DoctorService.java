package Service;

import java.util.List;

import DAO.DoctorDao;
import Entity.Doctor;

public class DoctorService 
{
	
	public void viewDoctors() 
	{
		DoctorDao doctordao = new DoctorDao();
		List<Doctor> doctors = doctordao.viewAllDoctors();
		for(Doctor dr:doctors) 
		{
			System.out.println("************************");
			System.out.println("Doctor id: "+dr.getId());
			System.out.println("Doctor Specialization: "+dr.getSpec());
			System.out.println("Doctor Name: "+dr.getName());
			System.out.println("************************");
		}
	}
}