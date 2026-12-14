package WrapperClas;

import java.util.ArrayList;
import java.util.Arrays;

public class arraydemo2 {
	public static void main(String[] args) {
		// compare same index with two different arrays and creating the array for the matchone 

		int []a= {1,2,6,5};
		int []b= {1,3,5,6};
		Arrays.sort(a);
		ArrayList <Integer>ab=new ArrayList();
		
		for(int i =0;i<a.length;++i) {
			 for (int j = 0; j < b.length; j++) {
			//System.out.println(a[i]);
		
			if (a[i]==b[j]) {
				ab.add(a[i]);
			}
		}
		}
		//  System.out.println(ab); 
		
		Object []c=ab.toArray();
		//System.out.print(Arrays.toString(c));
		for (int i =0;i<c.length;++i) {
			System.out.println(c[i]);

		}
		
		String []s= {"a","b","c"};
		
		for (int i =s.length-1;0<=i;--i) {
			System.out.println(s[i]);

		}
		
	}

}
