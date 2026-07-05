package JavaCodingInterviewQuestions;

import java.util.Scanner;

public class AcceptsArrayAndReturnSumOfElements {
	public static void main(String[] args) {
		
		System.out.println("enter array of elements");
		Scanner scan=new Scanner(System.in);
		int number=scan.nextInt();	
		System.out.println(sumOfArray(scan,number));
		
		
		
			
	}
	private static int sumOfArray(Scanner scan,int num)
	{
		int a[]=new int[num];
		int sum=0;
		for(int i=0;i<a.length;i++) {
			a[i]=scan.nextInt();
			sum=sum+a[i];
		}
		return sum;
		
	}

}
