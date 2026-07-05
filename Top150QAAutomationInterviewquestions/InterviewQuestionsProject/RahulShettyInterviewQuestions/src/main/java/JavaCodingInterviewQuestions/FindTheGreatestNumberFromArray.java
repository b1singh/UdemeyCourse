package JavaCodingInterviewQuestions;

public class FindTheGreatestNumberFromArray {
	public static void main(String[] args) {
		int a[]= {1,4,8,15,17};
		int min=a[0];
		int max=a[0];
		int secondlargest=0;
		for(int i=0;i<a.length;i++) {
			if(max<a[i]) {
				secondlargest=max;
				max=a[i];
			}else if(secondlargest<a[i]) {
				secondlargest=a[i];
			}
			
		}
	System.out.println(secondlargest);
	}
	

}
