package DAO;

import java.util.ArrayList;
import java.util.List;

import Entity.Patient;

public class PatientDao 
{
	private static List<Patient> patients = new ArrayList<>();
	
	public Patient add(Patient patient) 
	{
		patients.add(patient);
		return patient;
	}
	
	public Patient view(final int id) 
	{
		for(Patient patient:patients) 
		{
			if (patient.getpid()==id) 
			{
				return patient;
			}
		}
		throw new RuntimeException("Patient not found.");
	}
}