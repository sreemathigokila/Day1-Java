import java.util.Scanner;
public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in); 
		System.out.println("Enter the no of student:");
		int n=sc.nextInt();
		Student[] s=new Student[n];
		for(int i=0;i<n;i++) {
			System.out.println("Enter id: "+i+":");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter name "+i+":");
			String name=sc.nextLine();
			System.out.println("Enter dept: "+i+":");
			String dept=sc.next();
			s[i]=new Student(id,name,dept);
		}
		for(int i=0;i<n;i++) {
			System.out.println("Student Details of "+i+":");
			System.out.println("Id:"+s[i].studentId);
			System.out.println("Name:"+s[i].studentName);
			System.out.println("Department:"+s[i].department);
			System.out.println();
		}
		
	}

}
