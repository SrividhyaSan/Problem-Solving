package StudyOpedia;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class MapUserInput {
    public static void main(String []args) {
        Scanner sc=new Scanner(System.in);
        LinkedHashMap<String,Integer> m=new LinkedHashMap<>();
//        int sal = Integer.parseInt(sc.nextLine());
        int sal=sc.nextInt();
        sc.nextLine();
        while (sc.hasNextLine()){
            String k = sc.nextLine();
            if(!k.equals("finish")) {
                if (sc.hasNextInt()) {
                    int v = sc.nextInt();
                    sc.nextLine();
                    m.put(k, v);
                } else break;
            }
            else break;
        }
        System.out.println(m);

    }
}
