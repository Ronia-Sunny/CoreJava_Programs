package DAO;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import Entity.Appointment;

public class AppointmentDao 
{
	static List<Appointment> appointments = new ArrayList<>();
	List<Appointment> patient_appointments = new ArrayList<>();
	
	public Appointment add(Appointment appointment) 
	{
		for (Appointment existing : appointments)
		{
			if (existing.getPatientId() == appointment.getPatientId() && 
					existing.getId().equals(appointment.getId()))
			{
				throw new RuntimeException("Patient already has appointment with doctor.");
			}
		}
		appointments.add(appointment);
		return appointment;
	}
	public Appointment remove(int id) 
	
	{
		Iterator<Appointment> iterator = appointments.iterator();
	    while (iterator.hasNext()) 
	    {
	        Appointment appointment = iterator.next();
	        if (appointment.getAppointmentId() == id) 
	        {
	            iterator.remove();  // Removes the current appointment safely
	            return appointment;
	        }
	    }
	    throw new RuntimeException("Appointment not found.");
	}
	
	
	public List<Appointment> getAppoinments(int patient_id)
	{
		patient_appointments.clear();
		for(Appointment appointment: appointments) 
		{
			if(appointment.getPatientId()==patient_id) 
			{
				patient_appointments.add(appointment);
			}
		}
		return patient_appointments;
	}
}

