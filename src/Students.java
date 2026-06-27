
public class Students {
	int id;
	String name;
	String dept;
	Students(){}
	Students(int id){
		this.id=id;
	}
	Students(int id,String name,String dept){
		this.id=id;
		this.name=name;
		this.dept=dept;
	}
	void display() {
		System.out.println("ID:"+id);
		System.out.println("Name:"+name);
		System.out.println("Department:"+dept);
	}
}
