package JavaCodingInterviewQuestions;

public class CountNumberOFOccurranceOfCharacter {
	public static void main(String[] args) {
		String str="aaanjda";
		// find a occurrance of a character
		char c[]=str.toCharArray();
		int count=0;
		for(int i=0;i<c.length;i++) {
			if(c[i]=='a') {
				count++;
			}
		}
		System.out.println(count);

	}

}
