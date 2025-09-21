package StudyOpedia;
import java.util.*;
public class ZohoFolderPrgm {

	public static void main(String[] args) {
            String s="/p/..///../../c/..//a/./b";
            ArrayList<String> c = new ArrayList<>(Arrays.asList(s.split("/")));
            ArrayList<String> c1 = new ArrayList<>();
            for (String part : s.split("/")) {
                c1.add((part));
            }
            System.out.println("qn:"+s);
            System.out.println("splitted:"+c);
            c.removeAll(Arrays.asList(""));
            c.removeAll(Arrays.asList("."));
            System.out.println("removed:"+c);
            int n=c.size();
             for (int i = 0; i < c.size(); i++) {
//            	== operator checks for reference equality
                if (c.get(i).equals("..")) {
                    if (i > 0 && Character.isLetter(c.get(i - 1).charAt(0))) {
                        c.remove(i);  // Remove ".."
                        c.remove(i - 1);  // Remove the preceding element
                        i -= 2;  // Adjust index after removal
                    } else {
                        c.remove(i);  // Remove ".."
                        i--;  // Adjust index after removal
                    }
                }
            }
            int n1=c.size();

for(int i=0;i<n1;i++) {
    System.out.print("/"+c.get(i));	
}
        }
   

}
