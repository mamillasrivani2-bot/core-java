package svpcet;

abstract class Dom{
	abstract void sound();
	void eat() {
		System.out.println("animals are sleeping");
	}
}
class Tigger extends Dom{
	@Override
	void sound() {
		System.out.println("Tigger hunting");
	}
}
class Monkey extends Dom{
	@Override
	void sound() {
		System.out.println("Monkey eating banana");
	}
}
public class demo13{
	public static void main(String[]args) {
		Tigger t=new Tigger();
		t.sound();
		t.eat();
		Monkey m=new Monkey();
		m.sound();
	}
}
		
