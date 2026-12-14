package String;
import OOPS.encapsulation;

import java.util.Arrays;

public class Split {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Abhishek@nikam";
		
		String [] n=s.split("@");
		try {
		System.out.println((n[3]));
		}
		catch (Exception e) {
			System.out.println("This an Error");
		}
		
		/*encapsulation e= new encapsulation();
		e.setName("kerain");
		System.out.println(e.getName());*/

	}

}
