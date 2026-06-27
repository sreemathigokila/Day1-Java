import java.util.*;
public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in); 
		System.out.println("Enter the no of employee:");
		int n=sc.nextInt();
		Employee[] e=new Employee[n];
		for(int i=0;i<n;i++) {
			System.out.println("Enter id: "+i+":");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter name "+i+":");
			String name=sc.nextLine();
			System.out.println("Enter salary: "+i+":");
			String salary=sc.next();
			e[i]=new Employee(id,name,salary);
		}
		for(int i=0;i<n;i++) {
			System.out.println("Employee Details of "+i+":");
			System.out.println("Id:"+e[i].empId);
			System.out.println("Name:"+e[i].empName);
			System.out.println("Salary:"+e[i].salary);
			System.out.println();
		}
		
	}

}
