package WrapperClas;
import java.util.Arrays;
import java.util.Scanner;

public class array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Object [][]n= {{10,20,50},
				{30,40,"shaggy"},
				{50,60,40,60}};
		
		//first method
		//System.out.println(Arrays.deepToString(n));		}
	
		Object[] []a= {n[0],n[1]};
	
		//second method
		for (int i=0;i<a.length;++i)
		{
			for (int j=0;j<a[i].length;++j)
			{
				System.out.print(a[i][j]+" ");
				}
			System.out.println();
			
		}
	
		 
		

	}
}


