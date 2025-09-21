package StudyOpedia;

import java.util.*;

public class parenthesisChk {

	public static void main(String[] args) {
        Stack<Character> st = new Stack<>();
		String a = "{([{]}()){}}";
		String b;
		System.out.println("qn:  "+a);
		char ch ='t';
		int n=a.length();
		for(int i=0;i<n;i++) {
			if(a.charAt(i)=='{' || a.charAt(i)=='[' || a.charAt(i)=='(') {
			st.push(a.charAt(i));	
			System.out.println("stack:  "+i+" "+st);
			}			 
			else if(a.charAt(i)==']' && st.pop()!='[') {
				ch='f';
			break;
			}
			else if(a.charAt(i)=='}' && st.pop()!='{') {
				ch='f';
			break;
			}
			else if(a.charAt(i)==')' && st.pop()!='(') {
				ch='f';
			break;
			}
		}
		b=(ch=='t'&& st.isEmpty() ) ? " balanced" :"not balanced";
		System.out.println("final st: "+st);
		System.out.print(b);
	}
}
