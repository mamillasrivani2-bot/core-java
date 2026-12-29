package svpcet;

public class demo23 {
	public static void main(String[]args) {
		String name=null;
		try {
			System.out.println(name.length());
		}
		catch(NullPointerException e) {
			System.out.println(e.getMessage());
		}
	}
}
	