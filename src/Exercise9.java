import java.util.Scanner;
public class Exercise9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Basic Salary:");
		int salary=sc.nextInt();
		int HRA=salary*20/100;
		int DA=salary*10/100;
		int n=salary+HRA+DA;
		int tax=n*5/100;
		System.out.println("Salary Slip:");
		System.out.println("Basic Salary:"+salary);
		System.out.println("HRD:"+HRA);
		System.out.println("DA:"+DA);
		System.out.println("Tax:"+tax);
	}

}
