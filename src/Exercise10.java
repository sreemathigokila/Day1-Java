import java.util.Scanner;
public class Exercise10 {
	public static void temporary(int num1,int num2) {
		int temp;
		temp=num1;
		num1=num2;
		num2=temp;
		System.out.println("After swap using temporary variable:");
		System.out.println("Num1:"+num1);
		System.out.println("Num2:"+num2);
	}
	public static void without1(int num1,int num2) {
		num1=num1*num2;
		num2=num1/num2;
		num1=num1/num2;
		System.out.println("After swap using division:");
		System.out.println("Num1:"+num1);
		System.out.println("Num2:"+num2);
	}
	public static void without2(int num1,int num2) {
		num1=num1+num2;
		num2=num1-num2;
		num1=num1-num2;
		System.out.println("After swap using addition:");
		System.out.println("Num1:"+num1);
		System.out.println("Num2:"+num2);
	}
	public static void without3(int num1,int num2) {
		num1=num1^num2;
		num2=num1^num2;
		num1=num1^num2;
		System.out.println("After swap using XOR:");
		System.out.println("Num1:"+num1);
		System.out.println("Num2:"+num2);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter num1:");
		int num1=sc.nextInt();
		System.out.println("Enter num2:");
		int num2=sc.nextInt();
		temporary(num1,num2);
		without1(num1,num2);
		without2(num1,num2);
		without3(num1,num2);
	}

}
