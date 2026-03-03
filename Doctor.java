public class Doctor {

	private int DoctorIDNumber;
	private String DoctorName;
	private String DoctorPhoneNumber;
	private String WorkingHoursForDoctor;
	private int yearsOfExperience;
	private String Specialty;
	private String Address;
	private int IDENumber;
	


	public Doctor(int DoctorIDNumber, String DoctorName, String DoctorPhoneNumber, String WorkingHoursForDoctor, int yearsOfExperience, String Specialty,  String Address ,int IDENumber ) {
		super();
		DoctorIDNumber = DoctorIDNumber;
		DoctorName = DoctorName;
		this.DoctorPhoneNumber = DoctorPhoneNumber;
		this.WorkingHoursForDoctor = WorkingHoursForDoctor;
		this.yearsOfExperience = yearsOfExperience;
		this.Specialty = Specialty;
		this.Address = Address;
		this.IDENumber = IDENumber;

		
	}



	public int getDoctorIDNumber() {
		return DoctorIDNumber;
	}



	public void setDoctorIDNumber(int doctorIDNumber) {
		DoctorIDNumber = doctorIDNumber;
	}



	public String getDoctorName() {
		return DoctorName;
	}



	public void setDoctorName(String doctorName) {
		DoctorName = doctorName;
	}



	public String getDoctorPhoneNumber() {
		return DoctorPhoneNumber;
	}



	public void setDoctorPhoneNumber(String doctorPhoneNumber) {
		DoctorPhoneNumber = doctorPhoneNumber;
	}



	public String getWorkingHoursForDoctor() {
		return WorkingHoursForDoctor;
	}



	public void setWorkingHoursForDoctor(String workingHoursForDoctor) {
		WorkingHoursForDoctor = workingHoursForDoctor;
	}



	public int getYearsOfExperience() {
		return yearsOfExperience;
	}



	public void setYearsOfExperience(int yearsOfExperience) {
		this.yearsOfExperience = yearsOfExperience;
	}



	public String getSpecialty() {
		return Specialty;
	}



	public void setSpecialty(String specialty) {
		Specialty = specialty;
	}



	public String getAddress() {
		return Address;
	}



	public void setAddress(String address) {
		Address = address;
	}



	public int getIDENumber() {
		return IDENumber;
	}



	public void setIDENumber(int iDENumber) {
		IDENumber = iDENumber;
	}



}
