package svpcet;

class Wildani{
	void sound() {
		System.out.println("animal makes sound");
	}
}
class Lion extends Wildani{
	@Override
	void sound() {
		System.out.println("animal makes sound");
	}
}
class Rabbit extends Wildani{
	@Override
	void sound() {
		System.out.println("cat meows");
	}
}
public class demo12{
	public static void main(String[]args) {
		Wildani w;
		w=new Lion();
		w.sound();
		w=new Rabbit();
		w.sound();
	}
}

