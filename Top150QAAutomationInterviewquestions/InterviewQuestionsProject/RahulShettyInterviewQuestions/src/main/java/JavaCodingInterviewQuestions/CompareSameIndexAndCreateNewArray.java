package JavaCodingInterviewQuestions;

import java.util.ArrayList;
import java.util.List;

public class CompareSameIndexAndCreateNewArray {
	public static void main(String[] args) {
		int a[]= {1,4,5,7};
		int b[]= {6,4,3,7};
		List<Integer>mylist=new ArrayList<Integer>(); // declared the array list 
		//as i don't know the size of array
		for(int i=0;i<a.length;i++) {
			if(a[i]==b[i]) {
				mylist.add(a[i]);
			}
		}
		System.out.println(mylist);
	}
}
