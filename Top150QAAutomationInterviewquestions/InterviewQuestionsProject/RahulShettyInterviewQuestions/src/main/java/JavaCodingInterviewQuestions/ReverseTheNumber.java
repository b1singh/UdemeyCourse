package JavaCodingInterviewQuestions;

public class ReverseTheNumber {
	public static void main(String[] args) {
		int num=543;
		int num1;
		int sum=0;
		while(num>0) {
			num1=num%10;
			sum=sum*10+num1;
			num=num/10;
		}
		System.out.println(sum);
		
		
		
	}

}
