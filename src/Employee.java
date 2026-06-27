
public class Employee {
	int empId;
	String empName;
	String salary;
	Employee(int empId,String empName,String salary){
		this.empId=empId;
		this.empName=empName;
		this.salary=salary;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId=empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName=empName;
	}
	public String getSalary() {
		return salary;
	}
	public void setSalary(String salary) {
		this.salary=salary;
	}
}
