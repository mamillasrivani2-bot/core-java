package svpcet;

import java.io.*;

public class demo20 {
	static void readFile() throws IOException{
		FileReader file=new FileReader("Student.txt");
		file.close();
	}
	public static void main(String[] args) {
		try {
			readFile();
		}
		catch(IOException e) {
			System.out.println("file error");
		}
	}
}