package svpcet;
interface Calculator{
	double add();
	double sub();
	
}
class are implements Calculator{
	public double add(double a,double b) {
		return a+b;
	}
	public double sub(double a,double b) {
		returna-b;
	}
	public double mul(double a,double b) {
		returna*b;
	}
}
public class demo15{
	public static void main(String[]args) {
		Calculates c=new value();
		c.add(10,30);
		c.sub(20,60);
		c.mul(33,37);
	}
}
