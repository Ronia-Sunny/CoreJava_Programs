package Entity;

public class Appointment {

	private int patientid;
	private int appointmentid;
	private String id;   //doc id
	
	public Appointment(int patientid,int appointmentid,String id)
	{
		this.patientid=patientid;
		this.appointmentid=appointmentid;
		this.id=id;
	}
	
	public void setPatientId(final int PatientId)
	{
		this.patientid=PatientId;
	}
	
	public void setAppointmentId(final int AppointmentId)
	{
		this.appointmentid=AppointmentId;
	}
	
	public void setId(final String Id)
	{
		this.id=Id;
	}
	
	public int getPatientId()
	{
		return this.patientid;
	}
	
	public int getAppointmentId()
	{
		return this.appointmentid;
	}
	
	public String getId()
	{
		return this.id;
	}

}