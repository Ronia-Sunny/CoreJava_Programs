package Service;

import java.util.List;
import java.util.Random;

import DAO.AppointmentDao;
import DAO.DoctorDao;
import DAO.PatientDao;
import Entity.Appointment;
import Entity.Doctor;
import Entity.Patient;

public class AppointmentService 
{
	List <Appointment> patient_appointment;
	AppointmentDao appointmentdao = new AppointmentDao();
	DoctorDao doctordao = new DoctorDao();
	PatientDao patientdao = new PatientDao();
	
	public void addAppointment(int patient_id, String doctor_id) 
	{
		Random random = new Random();
		try 
		{
			int id = Math.abs(random.nextInt());
			
			Doctor doctor = doctordao.view(doctor_id);
			Patient patient = patientdao.view(patient_id);
			
			Appointment appointment = new Appointment(patient_id, id, doctor_id);
			
			appointmentdao.add(appointment);
			
			System.out.println("--------APPOINTMENT DETAIL---------");
			System.out.println("Patient id: "+patient.getpid());
			System.out.println("Patient name: "+patient.getpname());
			System.out.println("Patient age: "+patient.getpage());
			System.out.println("Appointment Id: "+id);
			System.out.println("Doctor id: "+doctor.getId());
			System.out.println("Doctor Specialization: "+doctor.getSpec());
			System.out.println("Doctor Name: "+doctor.getName());
			System.out.println("----------------------------------");
		}
		catch(Exception e) 
		{
			System.out.println(e.getMessage());
		}
	}
	
	public void bookAppointment(int patientId, String doctorId) 
	{
      if (doctordao.hasToken(doctorId)) 
      {
          Random random = new Random();
          int appointmentId = random.nextInt(10000);
          Appointment appointment = new Appointment(patientId, appointmentId, doctorId);
          appointmentdao.add(appointment);
          doctordao.useToken(doctorId);

          System.out.println("Appointment booked successfully!");
         // System.out.println("Appointment ID: " + appointmentId);
      } 
      else 
      {
          System.out.println("Doctor has reached maximum appointments.");
      }
   }
	public void removeAppointment(int id) 
	{
		try 
		{
			Appointment appointment = appointmentdao.remove(id);
			
			Doctor doctor = doctordao.view(appointment.getId());

			Patient patient = patientdao.view(appointment.getPatientId());
			
			System.out.println("Patient id: "+patient.getpid());
			System.out.println("Patient name: "+patient.getpname());
			System.out.println("Patient age: "+patient.getpage());
			System.out.println("Appointment Id: "+id);
			System.out.println("Doctor id: "+doctor.getId());
			System.out.println("Doctor Specialization: "+doctor.getSpec());
			System.out.println("Doctor Name: "+doctor.getName());
			System.out.println("------------------------------");			
			
		}
		catch (Exception e) 
		{
			System.out.println(e.getMessage());
		}		
	}
	public void viewAppointmentsByPatientId(int id) 
	{
		patient_appointment = appointmentdao.getAppoinments(id);
		System.out.println("-----------------------------------");
		if(patient_appointment.isEmpty()) 
		{
			System.out.println("No appointments");
		}
		else 
		{
			for(Appointment appointment: patient_appointment) 
			{
				Doctor doctor = doctordao.view(appointment.getId());

				System.out.println("Appointment Id: "+appointment.getAppointmentId());
				System.out.println("Doctor id: "+doctor.getId());
				System.out.println("Doctor Specialization: "+doctor.getSpec());
				System.out.println("Doctor Name: "+doctor.getName());
			}
		}
		System.out.println("-----------------------------------");
	}
}






