package WrapperClas;

import java.util.ArrayList;

public class arraylistdemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Object>obj=new ArrayList<>();
		obj.add("denny");
		obj.add(5);
		obj.add(12.2);
		
		for (Object i:obj) {
			System.out.println(i);
		}

	}

}
