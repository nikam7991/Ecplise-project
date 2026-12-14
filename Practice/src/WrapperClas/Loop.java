package WrapperClas;

import java.util.Scanner;

public class Loop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner (System.in);
		
		int a =sc.nextInt();
		
		for (int i =0;i<=a;++i) {
			for (int j=5;j>i;--j) {
			System.out.print(" ");
		}
			for (int k=0;k<i;++k)
			{
				System.out.print(k+" ");

			}
		System.out.println();

		
	}
}
}
