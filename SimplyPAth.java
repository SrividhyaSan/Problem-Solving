import java.util.ArrayList;
import java.util.Stack;

public class SimplyPAth {
    public static void main(String[] args) {

   String a1[], s="/animal/./box/../../cat///./uh/./th/.";
   a1=s.split("/");

        Stack<String> st=new Stack<>();
        StringBuilder a=new StringBuilder();
        a1=s.split("/");
        for (String e : a1) {
            System.out.print(e + " ");}
        for (String e : a1) {
            if(e.equals("..") && !st.isEmpty())
                st.pop();
            else if (!e.equals(".") && !e.equals(" ") && !e.isEmpty()) {
                st.push("/"+e);
            }
        }
        for (String e : st) {
            a.append(e);
        }
        System.out.println();
        System.out.println(a);
    }
}
//        for(int i=0;i<s.length();i++){
//            if((s.charAt(i)!='/') &&(s.charAt(i)!='.' || s.charAt(i+1)!='/')){
//                a.append(s.charAt(i));
//                if(i<s.length()-1 && s.charAt(i+1)=='.')
//                {   a.append(s.charAt(i+1));
//                a.append(' ');}
//                if(i<s.length()-1 && s.charAt(i+1)=='/')
//                    a.append(' ');
//            }
//        }a1=(String.valueOf(a)).split("/");