package svpcet;

class Animal{
	int number=500;
	void display() {
		System.out.println("animals");
	}
}
class Dog extends Animal{
	int number=299;
	void display() {
		System.out.println("Dog");
	}
}
class Cat extends Animal{
	int number=390;
	void show() {
		System.out.println(super.number);
		System.out.println("vani");
	}
}
public class demo8{
	public static void main(String[]args) {
		Cat c=new Cat();
		c.show();
	}
}
	