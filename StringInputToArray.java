package StudyOpedia;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class StringInputToArray {

    public static void main(String []args) {
        Scanner sc = new Scanner(System.in);
        NoinputSize(sc);
        //String to array
    /*    String s=sc.nextLine();
        String []  sp=s.split(" ");
        List<Integer>al=new ArrayList<>();
for(String p:sp){
al.add(Integer.parseInt(p));
        }
for(int p:al){
    System.out.print(p +" ");
}
*/
    }
// input  without size
        public static void NoinputSize(Scanner sc){
        ArrayList<Integer> al= new ArrayList<>();
        while(sc.hasNextInt()){
            al.add(sc.nextInt());
        }
        for(int p:al){
            System.out.print(p+" ");
        }

    }
}
