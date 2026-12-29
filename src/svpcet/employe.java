package svpcet;

public class employe {
	int age;
	String name,college;
	Employe(String college,int age,String name){
		this.college=college;
		this.age=age;
		this.name=name;
	}
	void display() {
		System.out.println(college);
		System.out.println(age);
		System.out.println(name);
	}
	public static void main(String[]args) {
		Employe e=new Employe("svpp",19,"vani");
		e.display();
		Employe e=new Employe("svpcet",20,"rani");
		e1.display();
	}
}