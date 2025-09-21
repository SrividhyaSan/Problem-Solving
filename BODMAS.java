package StudyOpedia;

import java.util.ArrayList;
import java.util.Scanner;

public class BODMAS {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int n=s.length(),m=s.length()/2;
        ArrayList<Integer> v=new ArrayList<>();
        ArrayList<String> o=new ArrayList<>();
        for(int i=0;i<=m;i++){
            v.add(Integer.parseInt(s.charAt(i)+""));
            if(m+1+i<n) o.add(s.charAt(i+1+m)+"");
        }
         System.out.println(o);
                 System.out.println(v);
        n=o.size();
        for(int i=0;i<n;i++){
            if(o.get(i).equals("*") || o.get(i).equals("/")){
                int p=o.get(i).equals("*") ? v.get(i)*v.get(i+1) : v.get(i)/v.get(i+1);
                o.remove(i);
                v.set(i,p);
                v.remove(i+1);
                i--; //IMPORTANT  ----------------------
                n=o.size(); //IMPORTANT  ----------------------
            }
        }
        System.out.println(o);
        System.out.println(v);
        int r=v.get(0);
        for(int i=0;i<n;i++){
            if(o.get(i).equals("+")){
                r+=v.get(i+1)  ;
            }
            else if(o.get(i).equals("-"))  r-=v.get(i+1 )  ;
        } System.out.println(o);
        System.out.println(v);
        System.out.println(r);
    }
}