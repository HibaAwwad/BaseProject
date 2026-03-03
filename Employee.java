public class Employee {
	private int EmployeeIDNumber;
	private String EmployeeName;
	private String EmployeePhoneNumber;
	private int EmployeeWorkingHours;
	private String EmployeeEmail;
	


	public Employee(int EmployeeIDNumber, String EmployeeName, String EmployeePhoneNumber, int EmployeeWorkingHours, int WorkingHours,  String EmployeeEmail ) {
		super();
		EmployeeIDNumber = EmployeeIDNumber;
		EmployeeName = EmployeeName;
		this.EmployeePhoneNumber = EmployeePhoneNumber;
		this.EmployeeWorkingHours = EmployeeWorkingHours;
		this.EmployeeEmail = EmployeeEmail;
		
		
	}



	public int getEmployeeIDNumber() {
		return EmployeeIDNumber;
	}



	public void setEmployeeIDNumber(int employeeIDNumber) {
		EmployeeIDNumber = employeeIDNumber;
	}



	public String getEmployeeName() {
		return EmployeeName;
	}



	public void setEmployeeName(String employeeName) {
		EmployeeName = employeeName;
	}



	public String getEmployeePhoneNumber() {
		return EmployeePhoneNumber;
	}



	public void setEmployeePhoneNumber(String employeePhoneNumber) {
		EmployeePhoneNumber = employeePhoneNumber;
	}



	public int getEmployeeWorkingHours() {
		return EmployeeWorkingHours;
	}



	public void setEmployeeWorkingHours(int employeeWorkingHours) {
		EmployeeWorkingHours = employeeWorkingHours;
	}



	public String getEmployeeEmail() {
		return EmployeeEmail;
	}



	public void setEmployeeEmail(String employeeEmail) {
		EmployeeEmail = employeeEmail;
	}
}
