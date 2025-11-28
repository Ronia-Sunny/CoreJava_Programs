package MainMenu;
import java.util.Scanner;

import Service.AppointmentService;
import Service.DoctorService;
import Service.PatientService;

public class Main {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		PatientService patientservice = new PatientService();
		AppointmentService appointmentservice = new AppointmentService();
		DoctorService doctorservice = new DoctorService();

		int number,patient_id,age,appointment_id;
		String patient_name, doctor_id;
		do 
		{
			System.out.println("-------APPOINMENT MANAGEMENT------");
			System.out.println("1. Book appointment:");
			System.out.println("2. View patient details: ");
			System.out.println("3. Cancel Appointment: ");
			System.out.println("4. Exit");
			System.out.println("----------------------------------");
			
			System.out.print("Enter your choice: ");
			number = sc.nextInt();
			sc.nextLine();			
			
			
			switch(number) 
			{
			case 1:
				System.out.println("Are you registered user(Y/N): ");
				String reg_user = sc.nextLine();
				if (reg_user.toLowerCase().equals("n")||reg_user.toLowerCase().equals("no")) 
				{
					
					System.out.println("------Enter the following patient details to book appointment------");
					System.out.println("Name: ");
					patient_name = sc.nextLine();
					System.out.println("Age: ");
					age = sc.nextInt();
					sc.nextLine();
					System.out.println("-------List of Doctors-------");
					doctorservice.viewDoctors();
					System.out.println("----------------------------");
					System.out.println("Doctor ID: ");
					doctor_id = sc.nextLine();
					patientservice.addPatient(patient_name, age, doctor_id);
					appointmentservice.bookAppointment(patient_name.hashCode(), doctor_id);
							
				}
				else 
				{
					System.out.println("*******Book Appointment*******");
					
					System.out.println("Patient ID:");
					patient_id = sc.nextInt();
					sc.nextLine();
					System.out.println("-------List of Doctors-------");
					doctorservice.viewDoctors();
					System.out.println("----------------------------");
					System.out.println("Doctor ID: ");
					doctor_id = sc.nextLine();
					appointmentservice.addAppointment(patient_id, doctor_id);
				}			
				break;
			case 2:
				System.out.println("-------View Patient Details-------");
				System.out.println("Patiend Id: ");
				patient_id = sc.nextInt();
				patientservice.viewPatient(patient_id);
				break;
			case 3:
				System.out.println("-----Cancel appointment-----");
				System.out.println("Appointment ID: ");
				appointment_id = sc.nextInt();
				appointmentservice.removeAppointment(appointment_id);
				break;
			case 4:
				System.out.println("Thank you for Visting...");
				break;
			default:
				System.out.println("Ïnvalid Choice. Try again.");
				break;
			}
		
		}while(number!=4);
		sc.close();

	}

}

