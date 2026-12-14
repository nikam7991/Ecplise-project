package String;

import java.util.Arrays;

public class arrayquestion {
	

void m1() {
		
		int []a= {20,10,30,50,40};
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));

		
}
void m2() {
	int []n= {1,3,5,6,10};
	int s = 0;
	for (int i= 0;i<n.length-1;++i) {
		 s=n[i+1]-n[i];
	}
	System.out.println(s);
}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		arrayquestion a=new arrayquestion();
		a.m1();
		a.m2();
		int n=0;
		while (n<=45) {		
			n+=5;
			
			
		}
		System.out.println(n);

		
			
		
	}

}
