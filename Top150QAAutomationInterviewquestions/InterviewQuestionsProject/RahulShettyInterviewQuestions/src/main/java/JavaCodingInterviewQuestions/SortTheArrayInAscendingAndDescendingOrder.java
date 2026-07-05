package JavaCodingInterviewQuestions;

public class SortTheArrayInAscendingAndDescendingOrder {
	public static void main(String[] args) {
		int a[]= {1,2,3,4,5};
		// sort the array in ascending order
		int temp=0;
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]<a[j]) {
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println("ascending order");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		// descending order
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]>a[j]) {
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println("descending order");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		
	}

}
