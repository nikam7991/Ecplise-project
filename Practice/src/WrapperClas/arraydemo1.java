package WrapperClas;

public class arraydemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int []n= {1,2,3,4};
		int j=0;
		for (int i=0;i<n.length-1;++i) {
			j=n[i+1]-n[i];
		}
		System.out.println(j);
		
		
		//second question palidrome
		
		String a= "madam";
		String rev="";		

		for (int i=a.length()-1;i>=0;i--) {
			 rev=rev+ a.charAt(i);	
		}
		
		if (a.equals(rev)) {
			System.out.println("it is palidrome");
		}
		else {
			System.out.println("it is not palidrome");

		}
	}

}
