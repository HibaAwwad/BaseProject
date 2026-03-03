public class patients_Drug_Doctor  {
	private int PatientIDNumber;
	private String Drugname;
	private int DoctorIDNumber;
	


	public patients_Drug_Doctor (int PatientIDNumber, String Drugname, int DoctorIDNumber) {
		super();
		this.PatientIDNumber = PatientIDNumber;
		this.Drugname = Drugname;
		this.DoctorIDNumber = DoctorIDNumber;
		
		
	}



	public int getPatientIDNumber() {
		return PatientIDNumber;
	}



	public void setPatientIDNumber(int patientIDNumber) {
		PatientIDNumber = patientIDNumber;
	}



	public String getDrugname() {
		return Drugname;
	}



	public void setDrugname(String drugname) {
		Drugname = drugname;
	}



	public int getDoctorIDNumber() {
		return DoctorIDNumber;
	}



	public void setDoctorIDNumber(int doctorIDNumber) {
		DoctorIDNumber = doctorIDNumber;
	}

}
