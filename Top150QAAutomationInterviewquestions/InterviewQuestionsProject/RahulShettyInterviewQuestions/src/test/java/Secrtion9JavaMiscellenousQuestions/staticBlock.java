package Secrtion9JavaMiscellenousQuestions;

public class staticBlock {
	public staticBlock() {
		// TODO Auto-generated constructor stub
		System.out.println("in constructor");
	}
	{
		System.out.println("in class block");
	}
	static {
		System.out.println("in static bloc");
	}
	public static void main(String[] args) {
		staticBlock sb=new staticBlock();
	}

}
