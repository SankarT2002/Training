package stringoperations;
import java.util.*;

public class StringTaskTwo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		//6.hastags
		System.out.println("Enter the string to get hastags");
		String hastag=sc.nextLine();
		
		String[] hastags=hastag.split(" ");
		for (int j = 0; j < hastags.length; j++) {
			if(hastags[j].startsWith("#")) {
			System.out.println(hastags[j]);
			}
		}
		
		//7.credit card number mask
		
		System.out.println("Enter your credit card number for masking:");
		String cardno=sc.nextLine();
		
		String []card=cardno.split("-");
		int len=card.length;
		
		for (int i = 0; i < card.length; i++) {
			if(i<3) {
				System.out.print(card[i].replaceAll(".","*")+"-");
			}
			else {
				System.out.print(card[i]);
			}
			
		}
		
		//8. extract phone numbers from a given text
		
		System.out.println("Enter the string to get mobile number: ");
		String phonestring=sc.nextLine();
		
		for (int i = 0; i < phonestring.length(); i++) {
			char cha=phonestring.charAt(i);
			if(Character.isDigit(cha)) {
				System.out.print(cha);
			}	
		}
		  
		
		//9.remove tags from html elements
		System.out.println("Enter the html element string: ");
		String htmlelement=sc.nextLine();
		
		String content=htmlelement.replaceAll("<[^>]+>", "");
		
		System.out.println(content);
		
		
		//10.anagram
		
		System.out.println("Enter the two strings:");
		String str1=sc.nextLine();
		String str2=sc.nextLine();
		
		if(str1.length()!=str2.length()) {
			System.out.println("Not Anagrams");
		}
			
		char [] ch1=str1.toCharArray();
		
		char [] ch2=str2.toCharArray();	
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		if(Arrays.equals(ch1, ch2)) {
			System.out.println("Anagrams!!!");
		}
		else {
			System.out.println("Not Anagrams");
		}
	
		//11.count para 
		
		System.out.println("Enter the para: ");
		String para=sc.nextLine();
		
		para=para.toLowerCase().replaceAll("[^a-zA-Z]"," ");
		
		String[]words=para.split(" ");
		
		Arrays.sort(words);
		
		String freq=words[0];
		int current=1,max=1;
		
		for (int i = 1; i < words.length; i++) {
			if(words[i].equals(words[i-1])) {
				current++;
			}
			else {
				current=1;
			}
			if(current>max) {
				max=current;
				freq=words[i];
			}
		}
		System.out.println("Word is:  "+freq+"   Times: "+max);
		
		

	}
}
