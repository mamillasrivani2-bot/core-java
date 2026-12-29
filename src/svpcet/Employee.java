package svpcet;

public class Employee {
	int age;
	String college;
	Employee(String college){
		this.college=college;
		this.age=age;		
	}
	void display() {
		System.out.println(college);
		System.out.println(age);
	}
	public static void main(String[] args) {
		Employee e=new Employee("svpcet 20");
		e.display();
		Employee e1=new Employee("svpe 18")
		e1.display();	
	}
}