package JavaCodingInterviewQuestions;

public class FindPalindromeOfString {
	public static void main(String[] args) {
		String str="madam";
		String st="";
		for(int i=str.length()-1;i>=0;i--) {
			st=st+str.charAt(i);
		}
		if(st.equals(str)) {
			System.out.println("string is palindrome");
		}else {
			System.out.println("string is not palindrome");
		}
	}
	

}
