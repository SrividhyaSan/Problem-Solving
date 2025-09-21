package StudyOpedia;

public class PatternCntNum {
    public static void main(String[] args) {
        int n=7;
        StringBuilder a=new StringBuilder("1");
        StringBuilder b=new StringBuilder();
        for(int i=0;i<n;i++) {
            int c = 1, m= a.length();
            for (int j = 0; j < m; j++) {
                if (j < m - 1 && a.charAt(j) == a.charAt(j + 1)) {
                    c++;
                } else {
                    b.append(c + "" + a.charAt(j));
                    c = 1;
                }
            }
            System.out.println(a);
//            a = new StringBuilder(b); // Assigns a new StringBuilder based on 'b'
//            b = new StringBuilder();  // Creates a new empty StringBuilder
            a.setLength(0);
            a.append(b); // Copy b's content into a not b memory
            //  a=b; you're not copying the content of b into a. Instead, you're changing the reference of a to point to b,
            //  Now, both a and b refer to the same object in memory.
            //Any changes to b will also affect a, since they now reference the same object.
            b.setLength(0);
        }
    }
}
