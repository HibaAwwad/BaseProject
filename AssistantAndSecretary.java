package Try;

import java.util.Date;

public class AssistantAndSecretary {

	private int AssistantIDNumber;
	private String AssistantName;
	private Date AssistantDateOfBirth;
	private String AssistantGender;
	private int WorkingHours;
	private String Address;
	private int EmployeeIDNumber;
	


	public AssistantAndSecretary(int AssistantIDNumber, String AssistantName, Date AssistantDateOfBirth, String AssistantGender, int WorkingHours,  String Address ,int EmployeeIDNumber ) {
		super();
		AssistantIDNumber = AssistantIDNumber;
		AssistantName = AssistantName;
		this.AssistantDateOfBirth = AssistantDateOfBirth;
		this.AssistantGender = AssistantGender;
		this.WorkingHours = WorkingHours;
		this.Address = Address;
		this.EmployeeIDNumber = EmployeeIDNumber;

		
	}



	public int getAssistantIDNumber() {
		return AssistantIDNumber;
	}



	public void setAssistantIDNumber(int assistantIDNumber) {
		AssistantIDNumber = assistantIDNumber;
	}



	public String getAssistantName() {
		return AssistantName;
	}



	public void setAssistantName(String assistantName) {
		AssistantName = assistantName;
	}



	public date getAssistantDateOfBirth() {
		return AssistantDateOfBirth;
	}



	public void setAssistantDateOfBirth(Date assistantDateOfBirth) {
		AssistantDateOfBirth = assistantDateOfBirth;
	}



	public String getAssistantGender() {
		return AssistantGender;
	}



	public void setAssistantGender(String assistantGender) {
		AssistantGender = assistantGender;
	}



	public int getWorkingHours() {
		return WorkingHours;
	}



	public void setWorkingHours(int workingHours) {
		WorkingHours = workingHours;
	}



	public String getAddress() {
		return Address;
	}



	public void setAddress(String address) {
		Address = address;
	}



	public int getEmployeeIDNumber() {
		return EmployeeIDNumber;
	}



	public void setEmployeeIDNumber(int employeeIDNumber) {
		EmployeeIDNumber = employeeIDNumber;
	}
}
