package JavaCodingInterviewQuestions;

public class FindTheFibanocciSeries {
	public static void main(String[] args) {
		int a=0;
		int b=1;
		int c;
		int num=1;
		while(num<=5){
			 c=a+b;
			 a=b;
			 b=c;
			 System.out.println(c);
		num++;
		}
		
		
		
	}

}
