package WrapperClas;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class hashsetdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		Set hset = new HashSet();
		hset.add("denny");
		hset.add(12);
		hset.add(100);
		hset.add("rocky");
		hset.add(12);
		System.out.println(hset.size());
		
		/*for (int i=0;i<hset.size();i++) {
			System.out.println( );
		}*/
		
		// Enhanced for loop to iterate through the HashSet		
		for (Object i:hset) {
			System.out.println(i);
		}
		
		//covert hastset into ArrayList
		List ar =new ArrayList(hset);
		System.out.println(ar);


	}

}
