package Section5WebDriverAPIQuestion;

public class STringObjects {
	public static void main(String[] args) {
		String s="hello";
		String s1="hello";
        // abive only one object created beacuse the content is same.	
		String c=s.concat("world");
		String s3=new String("hello"); 
		// object created by string class everytime create new object
		String s4=new String("hello");
		// only one object is create because content is same
		
		// check immutable string
		s.concat("world");
		System.out.println(s);
		
		// equals and ==
		System.out.println(s.equals(s1)); //true
		System.out.println(s==s1); //true
		System.out.println(s.equals(c)); //false
		System.out.println(s1==c);  // false
		System.out.println(s1.equals(s3)); //true
		System.out.println(s1==s3); // false
		
		// stringBuffer and stringbuilder
		StringBuffer sb=new StringBuffer("hello");
		sb.append("world"); // concat the string
		sb.insert(0, "world"); // insert the keyworld on 0th index
		sb.replace(2, 4, "demo");
		sb.delete(0, 1);
		System.out.println(sb);
		
		
		
		
		
	
	}

}
