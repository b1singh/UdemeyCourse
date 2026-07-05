package JavaCodingInterviewQuestions;

public class CheckIfGivenNumberIsPrime {
	public static void main(String[] args) {
				int num=11;
				// first line to traverse the loop from 2 
				boolean flag=false;
				for(int i=2;i<num/2;i++) {
					if(num%i==0) {
						flag=true;
						break;
					}
				}
				if(flag){
					System.out.println("no is not prime");
				}else {
					System.out.println("no is prime");
				}
	}

}
