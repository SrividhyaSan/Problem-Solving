////package StudyOpedia;
//package StudyOpedia;
//
//public class java_Aggregate {
//private String state;
//private String country;
//java_Aggregate(String state, String country){
//	this.state=state;
//	this.country=country;
//}
//String getstate() {
//	return state;
//}
//String getcountry() {
//	return country;
//}
//}
//class emp{
//	private String name;
//	private java_Aggregate x;
//	emp(String name, java_Aggregate x){
//		this.name=name;
//		this.x=x;
//	}
//	java_Aggregate getaddr() {
//		return x;
//	}
//	String getname() {
//		return name;
//	}
//}
//class main {
//	public static void main(String [] args) {
//		java_Aggregate ob1 =new java_Aggregate("tokyo","Japan");
//		emp ob2= new emp("Sriv",ob1);
//		System.out.print(ob2.getname()+" "+ "is living in "+ ob2.getaddr().getstate()+"in "+ob2.getaddr().getcountry());
//	}
//}
////import java.util.*;
////public class shortCutZoho {
////	public static void main( String[] arg ) {
////		//ArrayList<String> sht=new ArrayList<>(Arrays.asList("zo","bf","an","cop"));
//////		ArrayList<String> ful =new ArrayList<>(Arrays.asList("zoho","break","and","corporation"));
////		String [] sht= {"zo","bf","an","cop"};
////		String [] ful= {"zoho","break","and","corporation"};
////		System.out.println("sht: "+sht);
////		System.out.println("fullform: "+ful);
////		String qn="zoandcop";
////		StringBuilder s=new StringBuilder();
////		int n=qn.length(),i,j=0,m=sht.length;
////	for(j=0;j<n;j++) {
////		s.append(qn.charAt(j));
////		for(i=0;i<m;i++) {
//////		if (s.toString().equals(sht[i])) {
////		if (String.valueOf(s).equals(sht[i])) {
////			System.out.print(ful[i]+" ");
////            s.setLength(0); // Clears the StringBuilder
////		}
////	}
////	}
////	
////	}
////}
////
//////import java.util.*;
//////
//////public class shortCutZoho {
//////    public static void main(String[] arg) {
//////        ArrayList<String> sht = new ArrayList<>(Arrays.asList("zo", "bf", "cop", "an"));
//////        ArrayList<String> ful = new ArrayList<>(Arrays.asList("zoho", "break","corporation","and"));
//////        
//////        System.out.println("sht: " + sht);
//////        System.out.println("fullform: " + ful);
//////        
//////        String qn = "zoandocop";  // Input abbreviation
//////        
//////        StringBuilder result = new StringBuilder();
//////        int n = qn.length(), i = 0, m = sht.size();
//////
//////        // Iterate over the input string 'qn'
//////        while (i < n) {
//////         boolean matched = false;
//////            // Check if any of the shortcuts matches the current position
//////            for (int j = 0; j < m; j++) {
//////                String shortcut = sht.get(j);
//////                if (qn.startsWith(shortcut, i)) {
//////                    result.append(ful.get(j)+" ");  // Append the corresponding full form
//////                    i += shortcut.length();     // Move the pointer 'i' ahead by the length of the shortcut
//////                 matched = true;
//////                    break;  // Exit the loop if a match is found
//////                }
//////            }
//////            
//////            
//////            if (!matched) {
//////                result.append(qn.charAt(i)+" ");
//////                i++;
//////            }
//////        }
//////        
//////        System.out.println("Result: " + result.toString());  // Final output with full forms
//////    }
//////}
////
