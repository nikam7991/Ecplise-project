package WrapperClas;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class arraylistdemo {

	public static void main(String[] args) {
		String a[]= {"a","b","c","d"};
		ArrayList<String>al=new ArrayList<>(Arrays.asList(a));;
		//print the arraylist
		System.out.println(al);
		
		//replacing elements by the index value
		al.set(2,"e");
		
		//adding the data into the arraylist by end
		al.add("f");
		System.out.println(al);
		
		// Getting an element from the ArrayList using its index with the get() method	
		System.out.println(al.get(1));
		
		//The lenght of the  arraylist by size method
		System.out.println(al.size());
		
		al.remove(4);
		System.out.println(al);
		
		//print only value or element of the arraylist using for loop
		for (int i=0;i<al.size();++i) {
			System.out.println(al.get(i));
		}
		
		// removing  multiple elements from arraylist.
		List a1=new ArrayList();
		a1.add("a");
		a1.add("e");
		
		al.removeAll(a1);
		System.out.println("remove the elements "+al);
		
		List a2=new ArrayList();
		a2.add(0,"a");
		a2.add(1,"c");
		al.addAll(a2);
		System.out.println("adding the elements "+al);
		String value=al.get(2);
		al.set(0, value);
		System.out.println(al);
		String value1=al.get(3);
		al.set(2, value1);
		System.out.println(al);
		al.set(1, "b");
		System.out.println(al);
		String value2=al.get(1);
		al.set(3, value2);
		System.out.println(al);
		al.set(3, "d");
		System.out.println(al);



		

		


		

		

	}

}
