package application;

public class Patient {
    private  int PatientIDNumber ;
    private  String PatientNames ;
    private String PatientAddress ;
    private String  PatientDateOfBirth ;
    private String PatientGender;
    private String PhoneNumberOREmail ;
    private  String MedicalHistory ;
    private int PatientWeight ;
    private int  DoctorIDNumber ;
    public Patient(int patientIDNumber, String patientNames, String patientAddress, String patientDateOfBirth,
                    String patientGender, String phoneNumberOREmail, String medicalHistory, int patientWeight,
                    int doctorIDNumber) {
        super();
        this.PatientIDNumber = patientIDNumber;
        this.PatientNames = patientNames;
        this.PatientAddress = patientAddress;
        this.PatientDateOfBirth = patientDateOfBirth;
        this.PatientGender = patientGender;
        this.PhoneNumberOREmail = phoneNumberOREmail;
        this.MedicalHistory = medicalHistory;
        this.PatientWeight = patientWeight;
        this.DoctorIDNumber = doctorIDNumber;
    }
    public int getPatientIDNumber() {
        return PatientIDNumber;
    }
    public void setPatientIDNumber(int patientIDNumber) {
        PatientIDNumber = patientIDNumber;
    }
    public String getPatientNames() {
        return PatientNames;
    }
    public void setPatientNames(String patientNames) {
        PatientNames = patientNames;
    }
    public String getPatientAddress() {
        return PatientAddress;
    }
    public void setPatientAddress(String patientAddress) {
        PatientAddress = patientAddress;
    }
    public String getPatientDateOfBirth() {
        return PatientDateOfBirth;
    }
    public void setPatientDateOfBirth(String patientDateOfBirth) {
        PatientDateOfBirth = patientDateOfBirth;
    }
    public String getPatientGender() {
        return PatientGender;
    }
    public void setPatientGender(String patientGender) {
        PatientGender = patientGender;
    }
    public String getPhoneNumberOREmail() {
        return PhoneNumberOREmail;
    }
    public void setPhoneNumberOREmail(String phoneNumberOREmail) {
        PhoneNumberOREmail = phoneNumberOREmail;
    }
    public String getMedicalHistory() {
        return MedicalHistory;
    }
    public void setMedicalHistory(String medicalHistory) {
        MedicalHistory = medicalHistory;
    }
    public int getPatientWeight() {
        return PatientWeight;
    }
    public void setPatientWeight(int patientWeight) {
        PatientWeight = patientWeight;
    }
    public int getDoctorIDNumber() {
        return DoctorIDNumber;
    }
    public void setDoctorIDNumber(int doctorIDNumber) {
        DoctorIDNumber = doctorIDNumber;
    }


}