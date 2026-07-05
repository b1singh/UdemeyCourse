package Secrtion9JavaMiscellenousQuestions;

public class ChildEmrites extends ParentAirCraft{

	@Override
	public void bodyColor() {
		// TODO Auto-generated method stub
		System.out.println("red color boidy");
		
	}
	public static void main(String[] args) {
		ChildEmrites child=new ChildEmrites();
		child.bodyColor();
		child.engine();
		child.safetyGuideline();
		
	}
	

}
