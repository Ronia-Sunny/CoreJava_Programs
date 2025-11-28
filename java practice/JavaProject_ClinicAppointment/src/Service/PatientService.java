package Service;

import java.util.*;


import DAO.PatientDao;
import Entity.Patient;
import Entity.Appointment;

public class PatientService 
{
	List<Appointment> appointments;
	PatientDao patientdao = new PatientDao();
	int id =100;
	AppointmentService appointmentService = new AppointmentService();

	public void addPatient(String name, int age, String doctorId) 
	{
//		Random random = new Random();
//		int id = random.nextInt(9000) + 1000;
		
		
		id = id + 1;
		patientdao.add(new Patient(id,name, age));
		appointmentService.addAppointment(id,doctorId);
		
	}

	public void viewPatient(int id) 
	{
		try {
	    Patient patient = patientdao.view(id);
	    
	    
	        System.out.println("************************");
	        System.out.println("Patient id: " + patient.getpid());
	        System.out.println("Patient name: " + patient.getpname());
	        System.out.println("Patient age: " + patient.getpage());
	        appointmentService.viewAppointmentsByPatientId(id);
	        System.out.println("************************");
	    
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	   
	}

}