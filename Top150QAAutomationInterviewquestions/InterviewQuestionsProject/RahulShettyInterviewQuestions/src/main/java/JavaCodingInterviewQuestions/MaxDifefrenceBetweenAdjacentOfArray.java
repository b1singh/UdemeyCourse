package JavaCodingInterviewQuestions;

public class MaxDifefrenceBetweenAdjacentOfArray {
	public static void main(String[] args) {
		int a[]= {1,4,8,15,17};
		int max=0;
		int b[]=new int[a.length-1];
		for(int i=0;i<a.length-1;i++) {
			if(a[i+1]-a[i]>max) {
				max=a[i+1]-a[i];
			}	
		}
		System.out.println(max);
	
	}

}
