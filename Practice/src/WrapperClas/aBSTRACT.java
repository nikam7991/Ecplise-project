package WrapperClas;

import java.io.IOException;

public class aBSTRACT {

	public static void main(String[] args){
		// TODO Auto-generated method stub
		
		// Auto boxing 
		// data convert into primitive into object 
		
		String  a ="1254";
		String b="10.25f";
		try {
		double  d= 12.1f;
		}
	catch (Exception e) {
			
			System.out.println("this an error");
	}

		
		
		double n2 =Double.parseDouble(b);

		
		int n=Integer.parseInt(a);
		
		System.out.println(n);
		//System.out.println(d);
		
		
		//un boxing 
		// data convert into object to primitive 
		
	//	b=String.valueOf(n2);
		System.out.println(n2);
		

		
	}

}
