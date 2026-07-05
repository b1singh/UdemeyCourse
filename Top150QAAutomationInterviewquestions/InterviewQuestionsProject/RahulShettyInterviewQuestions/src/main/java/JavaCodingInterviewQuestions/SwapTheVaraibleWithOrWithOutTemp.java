package JavaCodingInterviewQuestions;

public class SwapTheVaraibleWithOrWithOutTemp {
	public static void main(String[] args) {
		int a=10;
		int b=20;
		int temp=0;
		// with temp;
		temp=a;
		a=b;
		b=temp;
		System.out.println(a+"And "+b);
		// with out temp
		a=a+b; //30
		b=a-b; //10
		a=a-b; //20
		System.out.println(a+"And  "+b);
		
	}

}
