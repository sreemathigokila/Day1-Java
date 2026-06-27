import java.util.Scanner;
public class Exercise8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of marks:");
		int n=sc.nextInt();
		int[] mark=new int[n];
		for(int i=0;i<n;i++) {
			System.out.println("Enter the marks"+i+":");
			mark[i]=sc.nextInt();
		}
		int total=0;
		for(int i=0;i<n;i++) {
			total+=mark[i];
		}
		int avg=total/n;
		int per=avg;
		System.out.println("Total marks:"+total);
		System.out.println("Average marks:"+avg);
		System.out.println("Percentage:"+per+"%");
	}

}
