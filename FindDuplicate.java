package StudyOpedia;
import java.util.*;
public class FindDuplicate {
    public static void main(String[] args) {
        Set<Integer>s=new HashSet<>();
        boolean f=true;
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number of elem:");
int n=sc.nextInt();
int [] a=new int[n];
        System.out.println("Enter the "+n+" array elements:");
        for(int i=0;i<n;i++){
         a[i]=sc.nextInt();
        }
for(int i=0;i<n;i++){
if(s.contains(a[i])){
    f=false;

}
}

    }
}
