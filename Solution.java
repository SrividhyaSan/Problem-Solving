
package StudyOpedia;

import java.util.Arrays;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        String s="3[artf]4[bc]";
        int i=0,n;
        while(i<s.length()-1){
            if(s.charAt(i)>=0 && s.charAt(i)<='9'){
                n=0;
                while(i<s.length()-1 && s.charAt(i)>='0' && s.charAt(i)<='9'){
                    n=n*10+Integer.parseInt(s.charAt(i)+"");
                    i++;
                }
                i++;
                StringBuilder sb=new StringBuilder();
                while(i<s.length()-1 && s.charAt(i)!='[' && s.charAt(i)!=']' && !(s.charAt(i)<='9')){
                    sb.append(s.charAt(i));
                    i++;
                }
                for (int j=0;j<n;j++)
                 System.out.print(sb+" ");
                sb.setLength(0);
            }
            i++;
        }
             }
    }