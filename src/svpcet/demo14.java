package svpcet;

interface Wild{
	void sound();
	void eat();
}
class vani implements Wild{
	public void sound() {
		System.out.println("Raji eats rats ");
	}
	public void eat() {
		System.out.println("rani eats dosa");
	}
}
public class demo14{
	public static void main(String[]args) {
		vani c=new vani();
		c.sound();
		c.eat();
	}
}