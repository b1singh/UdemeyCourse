package JavaCodingInterviewQuestions;

public class FindMinNumberAndMaxNumberFromMatrixArray {
	/*
	 2 4 5
	 3 4 7
	 1 3 9
	 */
	public static void main(String[] args) {
		// declare multidimentional array
		int a[][]= {{2,4,5},{3,4,7},{1,3,9}};
		int min=a[0][0];
		int max=a[0][0];
		// traverse the loop count the row count
		for(int i=0;i<3;i++) {
			// transerse the loop till column count
			for(int j=0;j<3;j++) {
				if(min>a[i][j]) {
					min=a[i][j];
				}
				if(max<a[i][j]) {
					max=a[i][j];
				}
			}
		}
		System.out.println(min+" And "+max);
	}

}
