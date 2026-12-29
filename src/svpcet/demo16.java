package svpcet;
import java.util.*;
public class demo16{
	public static void main(String[]args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("vani");
		s.add("raji");
		s.add("prema");
		s.add("kohili");
		s.add("rajath");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(1,"kiran");
		System.out.println("students"+s);
		s.remove("kohili");
		System.out.println("student"+s);
		System.out.println("size"+s.size());
		System.out.println("id vani present"+s.contains("vani"));
	}
	}