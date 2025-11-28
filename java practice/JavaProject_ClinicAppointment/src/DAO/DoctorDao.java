package DAO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Entity.Doctor;
//import Entity.Patient;

public class DoctorDao 
{
	private static List<Doctor> doctors = new ArrayList<>();
	private static Map<String, Integer> doctorTokens = new HashMap<>();
	
		
		static {
			doctors.add(new Doctor ("D001","Cardiologist","Dr A"));
			doctors.add(new Doctor ("D002","ENT","Dr B"));
			doctors.add(new Doctor ("D003","Gynacologist","Dr C"));
			doctors.add(new Doctor ("D004","nuero","Dr D"));
			doctors.add(new Doctor ("D005","Onco","Dr E"));
			doctors.add(new Doctor ("D006","Derma","Dr F"));
			
			for(Doctor doctor : doctors)
			{
				doctorTokens.put(doctor.getId(), 4); // initialize with 5 tokens
			}
			
		}
		public List<Doctor> viewAllDoctors()
		{
			return doctors;
		}
		
		public boolean hasToken(String doctorId) 
	    {
	        return doctorTokens.getOrDefault(doctorId, 0) > 0;
	    }
	
	    public void useToken(String doctorId) 
	    {
	    	doctorTokens.put(doctorId, doctorTokens.get(doctorId) - 1);
	    }
	    
	    public void releaseToken(String doctorId) 
	    {
	        doctorTokens.put(doctorId, doctorTokens.get(doctorId) + 1);
	    }
	
		
		public Doctor view(String id) 
		{
			for(Doctor doctor:doctors) 
			{
				if (doctor.getId().equals(id)) 
				{
					return doctor;
				}
			}
			throw new RuntimeException("Doctor not found.");
		}
	}

	