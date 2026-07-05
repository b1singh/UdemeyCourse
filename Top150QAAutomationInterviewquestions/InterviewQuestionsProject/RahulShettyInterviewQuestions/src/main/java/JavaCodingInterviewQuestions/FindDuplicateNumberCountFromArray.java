package JavaCodingInterviewQuestions;

import java.util.HashMap;
import java.util.Map;

public class FindDuplicateNumberCountFromArray {
	public static void main(String[] args) {
		int a[]= {4,5,5,5,4,6,6,9,4};
		Map<Integer, Integer>mymap=new HashMap<Integer, Integer>();
		for(int i=0;i<a.length;i++) {
			if(mymap.containsKey(a[i])) {
				mymap.put(a[i], mymap.get(a[i])+1);
			}else {
				mymap.put(a[i], 1);
			}
		}
		System.out.println(mymap);
	}

}
