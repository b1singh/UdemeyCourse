package JavaCodingInterviewQuestions;

import java.util.Scanner;

public class PrintMultiplyOfTableWithoutMultiplyOperator {
	public static void main(String[] args) {
		System.out.println("enter number");
		Scanner scan=new Scanner(System.in);
		int num=scan.nextInt();
		int multiply=0;
		for(int i=1;i<=10;i++) {
			multiply=num+multiply;
			System.out.println(multiply);
		}
	}

}
