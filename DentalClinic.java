public class DentalClinic {

	private int DentalCname;
	private String DentalPhoneNumber;
	private String Address;
	private String DentalSocialMediaWebsite;
	private int WorkingHoursForDoctor;
	private int DoctorIDNumber;
	


	public DentalClinic(int DentalCname, String DentalPhoneNumber, String Address, String DentalSocialMediaWebsite, int WorkingHoursForDoctor,int DoctorIDNumber) {
		super();
		DentalCname = DentalCname;
		DentalPhoneNumber = DentalPhoneNumber;
		this.Address = Address;
		this.DentalSocialMediaWebsite = DentalSocialMediaWebsite;
		this.WorkingHoursForDoctor = WorkingHoursForDoctor;
		this.DoctorIDNumber = DoctorIDNumber;
		
		
	}



	public int getDentalCname() {
		return DentalCname;
	}



	public void setDentalCname(int dentalCname) {
		DentalCname = dentalCname;
	}



	public String getDentalPhoneNumber() {
		return DentalPhoneNumber;
	}



	public void setDentalPhoneNumber(String dentalPhoneNumber) {
		DentalPhoneNumber = dentalPhoneNumber;
	}



	public String getAddress() {
		return Address;
	}



	public void setAddress(String address) {
		Address = address;
	}



	public String getDentalSocialMediaWebsite() {
		return DentalSocialMediaWebsite;
	}



	public void setDentalSocialMediaWebsite(String dentalSocialMediaWebsite) {
		DentalSocialMediaWebsite = dentalSocialMediaWebsite;
	}



	public int getWorkingHoursForDoctor() {
		return WorkingHoursForDoctor;
	}



	public void setWorkingHoursForDoctor(int workingHoursForDoctor) {
		WorkingHoursForDoctor = workingHoursForDoctor;
	}



	public int getDoctorIDNumber() {
		return DoctorIDNumber;
	}



	public void setDoctorIDNumber(int doctorIDNumber) {
		DoctorIDNumber = doctorIDNumber;
	}
}