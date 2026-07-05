package JavaCodingInterviewQuestions;

public class FindTheThridHigestNumberFromArray {
	public static void main(String[] args) {
		int a[]= {12,13,11,10,14,15};
		int highest=a[0];
		int secondHighest=0;
		int thirdhigest=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]>highest) {
				thirdhigest=secondHighest;
				secondHighest=highest;
				highest=a[i];
			} else if(a[i]>secondHighest) {
				thirdhigest=secondHighest;
				secondHighest=a[i];
				
			}
		}
		System.out.println(thirdhigest);
	}

}
