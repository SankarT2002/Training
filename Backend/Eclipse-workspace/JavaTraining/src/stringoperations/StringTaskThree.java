package stringoperations;
import java.util.*;

import org.w3c.dom.Text;

public class StringTaskThree {

	public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	//12.Longest Word
	
	System.out.println("Enter the para:");
	String longest="";
	String paragraph=sc.nextLine();
	
	paragraph=paragraph.replaceAll("[^a-zA-Z]"," ");
	
	String [] par=paragraph.split(" ");
	
	for (int i = 1; i < par.length; i++) {
		if(par[i].length()>longest.length()) {
			 longest=par[i];
		}
	}
	System.out.println("Longest Word: "+longest);
	
	//13.Duplicate removal
	System.out.println("Paragraph:");
	String duplicate=sc.nextLine();
	String res="";
	
	String [] dup=duplicate.split(" ");
	
	for (int i = 0; i < dup.length; i++) {
		boolean isduplicate=false;
		
		for (int j = 0; j <i; j++) {
			
		if(dup[i].equalsIgnoreCase(dup[j])) {
			isduplicate=true;
		}
		}
		
		if(!isduplicate) {
			res=res+dup[i]+" ";
		}
	}
	System.out.println(res.trim());
	
	
	//14.uuid numbers
	
	
	UUID uuid=UUID.randomUUID();
	System.out.println("The Generated UUID is : "+uuid);
	
	String uuidstr=uuid.toString();
	
	String nuuid=uuidstr.replaceAll("[^0-9]", "");
	
	System.out.println(" numberic  uuid is: "+nuuid);
	
	
	
	//15.Text compression
	
	System.out.println("Enter the string: ");
	String textcom=sc.nextLine();
	textcom=textcom.replaceAll("[^a-zA-Z]", " ");

	String [] text=textcom.split(" ");
	
	for (int i = 0; i < text.length; i++) {
		int count=1;
		for (int j = i+1; j <text.length; j++) {
			
			if(text[i].equalsIgnoreCase(text[j])) {
				text[j]= "";
				count++;
			}
			
		}
		System.out.print(text[i]+" {"+count+"}");
	}
	}

}
