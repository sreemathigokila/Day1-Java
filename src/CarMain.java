import java.util.*;
public class CarMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no of cars:");
		int n=sc.nextInt();
		Car[] c=new Car[n];
		for(int i=0;i<n;i++) {
			System.out.println("Enter brand: "+i+":");
			String brand=sc.next();
			sc.nextLine();
			System.out.println("Enter model "+i+":");
			String model=sc.nextLine();
			System.out.println("Enter price: "+i+":");
			long price=sc.nextLong();
			c[i]=new Car(brand,model,price);
		}
		for(int i=0;i<n;i++) {
			System.out.println("Car Details of "+i+":");
			System.out.println("Brand:"+c[i].brand);
			System.out.println("Model:"+c[i].model);
			System.out.println("Price:"+c[i].price);
			System.out.println();
		}
	}

}
