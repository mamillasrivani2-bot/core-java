package svpcet;
import java.util.*;
public class demo18 {
	public static void main(String[]args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"vani");
		s.put(102,"pandu");
		s.put(103, "pavan");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("pavan"));
		System.out.println(s.size());
		s.remove("vani");
		System.out.println(s);
	}
}
