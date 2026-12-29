package svpcet;
import java.util.*;
public class demo17{
	public static void main(String[]args) {
		Set<String> name=new HashSet<>();
		name.add("fish");
		name.add("pig");
		name.add("hen");
		System.out.println(name);
		System.out.println(name.contains("fish"));
		name.remove("fish");
		System.out.println(name);
		System.out.println(name.isEmpty());
		name.clear();
		System.out.println(name);
	}
}