import java.util.Scanner;
public class TypeConversion {
    public static void main(String [] args) {
       Scanner sc=new Scanner(System.in);
 System.out.println("Enter a number");
// int n=sc.nextInt();
        int n=5;
 for(int i=0;i<n*2-1;i++){
     for(int j=0;j<n;j++){
         if((i>=j && j%2==0 && i%2==0 && i+j<=n*2-2) ||(i>=j && j%2==1 && i%2==1 && i+j<=n*2-2))
             System.out.print("* ");
         else System.out.print("  ");
     }
     System.out.println();
 }
}
    }

