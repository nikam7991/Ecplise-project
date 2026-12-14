package WrapperClas;

import java.util.ArrayList;
import java.util.List;

public class arraydemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  
		List mylist = new ArrayList();
		mylist.add("abhi");
		mylist.add(12);
		mylist.add(12);
		mylist.add("abhi");
		mylist.add("abhi");
		
		mylist.add(2,"den");
		
		for (Object i:mylist) {
		System.out.println(i);
		
		}
		System.out.println(mylist.size());
	}

}
