package StudyOpedia;
import java.util.Scanner;
import java.util.ArrayList;
public class TCsFinanceCalculation {
    public static void main(String [] args) {
    Scanner s= new Scanner (System.in);
    System.out.print("enter the salary:");
    int sal=s.nextInt();
    ArrayList<String> catg=new ArrayList<>();
    ArrayList<Integer>amt=new ArrayList<>();
    String res=" ";
    for(int i=0;i<10;i++){
        System.out.print("enter the category(or done to finish):");
        res=s.next();
        if(!res.equals("finish")){
        catg.add(res);
        System.out.print("enter the amount: ");
        amt.add(s.nextInt());
                }
else break;
    }
    int exp=0;
    for(int i=0;i<amt.size();i++) {
    exp+=amt.get(i);
    }
    System.out.println("The salary is:"+sal);
    System.out.println("expenditure: "+exp);
    System.out.println("saving:"+ (sal-exp));
    for(int i=0;i<catg.size();i++){
        System.out.println("category: "+catg.get(i)+", expenditure: "+amt.get(i));
    }
    }
}