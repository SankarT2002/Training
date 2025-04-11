package stringoperations;
import java.util.*;

public class StringTaskone {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		//1.Email validation
		System.out.println("Enter your mail ");
		String email=sc.nextLine();
		
		if (email.contains("@")) {
			int l=email.length();
			if(email.endsWith(".com") || email.endsWith(".org")) {
				System.out.println("Valid email");
			}
			else {
				System.out.println("Enter a valid email with .com or .org");
			}
		}
		else {
			System.out.println("Does not contain @ enter a valid email");
		}
		
		
		//2.Domain name
		System.out.println("Enter your URL ");
		String url=sc.nextLine();
		
		
		
		if(url.startsWith("https://")) {
			url=url.substring(8);
		}
		else if(url.startsWith("http://")) {
			url=url.substring(7);
		}
		
		if(url.startsWith("www.")) {
		url=url.substring(4);
		}
		
		String domain=url.split("/")[0];
		
		System.out.println("Domain: "+domain);
		
		//3.password strength 
		
		System.out.println("Enter your password: ");
		
		String password=sc.nextLine();
		
		boolean hasupper=false,haslower=false,hasdigit=false,hasspecial=false;
		
		
		for(char c:password.toCharArray()) {
			if(Character.isUpperCase(c)) {
				hasupper=true;
			}
			else if(Character.isLowerCase(c)) {
				haslower=true;
			}
			else if(Character.isDigit(c)){
				hasdigit=true;	
			}
			else {
				hasspecial=true;
			}
			
		}
		
		if(password.length()>8 && hasupper && hasdigit && haslower && hasspecial) {
			System.out.println("Password is Strong");
		}
		else {
			System.out.println("password weak");
		}
		
		
		//4.parse csv file
		
		System.out.println("Enter the csv string: ");
		
		String csv=sc.nextLine();
		
		String values[]=csv.split(",");
		
		for(String value:values) {
			System.out.println(value.trim());
		}
	
	
	//5.palindrome
	System.out.println("Enter the content to check palindrome: ");
	String pal=sc.nextLine();
	
	
	String newsentence="";
	
	for (int i = 0; i < pal.length(); i++) {
		char ch=pal.charAt(i);
		if(Character.isLetterOrDigit(ch)) {
			newsentence=newsentence+Character.toLowerCase(ch);
		}
	}
	
	System.out.println(newsentence);
	
	StringBuffer sb=new StringBuffer(newsentence);
	
	sb=sb.reverse();
	
	if(newsentence.equals(sb.toString())) {
		System.out.println("Palindrome");
	}
	else {
		System.out.println(" not a Palindrome");
	}

	}
}
