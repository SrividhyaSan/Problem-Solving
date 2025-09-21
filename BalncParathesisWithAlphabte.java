package StudyOpedia;

public class BalncParathesisWithAlphabte {
    public static void main(String[] args) {
        StringBuilder s=new StringBuilder();
        StringBuilder s1=new StringBuilder();
        StringBuilder s2=new StringBuilder();

        s.append("(((((a)((b))");
        s1.append("((a+b)((b))");
        s2.append("(a))))))");
        System.out.println(s+" ans: " +balnc(s));
        System.out.println(s1 +" ans: " +balnc(s1));
        System.out.println(s2 +" ans: " +balnc(s2));
    }
    public static StringBuilder balnc(StringBuilder s){
        StringBuilder sb=new StringBuilder();
        int k=0,g=0,n=s.length(),m;
        int []a ={-1,-1,-1,-1,-1,-1};

        for(int i=0;i<s.length();i++){
            n=s.length();
            if(s.charAt(i)=='('){
                sb.append(s.charAt(i));
                a[k++]=i; // add (
            }
            else if(i==n-1 && s.charAt(i)==')' && sb.length()>0){
                a[0]=-1;
                sb.deleteCharAt(0);
            } // i=n-1 delete char(0)
            else if( i<n-1 && sb.length()>0 && s.charAt(i)==')'){
                sb.deleteCharAt(sb.length()-1);
                a[--k]=-1; // delete pair ()

            }
            else if(s.charAt(i)==')'&& sb.length()==0) {
                s.deleteCharAt(i);
                i--;//delete unbaln )))
            }
        }
        for(int p:a){
            if(p>-1){
                s.deleteCharAt(p-g++);
            }
        }
        return s;
    }
}
/*
 public static StringBuilder balnc(StringBuilder s) {
        int g = 0, n = s.length();

        StringBuilder[] sb = new StringBuilder[n];
        for (int i = 0; i < s.length(); i++) {
            char f='s';
            n = s.length();
            if (s.charAt(i) == '(')
                sb[i] = new StringBuilder(s.charAt(i) + ""); //add (

            if (s.charAt(i) == ')' && i < n - 1 ) {
                for (int j = sb.length - 1; j > -1; j--) {
                    if (sb[j] != null && sb[j].toString().equals("(")) {
                        sb[j].delete(0, sb[j].length());
                        f='n';
                        break; ///delete pair()()
                    }
                }
            }
            if (s.charAt(i) == ')' && i == n - 1 && sb[0].toString().equals("(")) {
                sb[0].delete(0, sb[0].length());
            } //i=n-1, delete char(0)

            if(f=='s' && s.charAt(i) == ')'){
            char c = 's';
            for (StringBuilder p : sb) {
                if (p != null && p.toString().equals("(")) {
                    c = 'n';
                    break;
                }
            }
                if (c == 's') {
                    s.deleteCharAt(i);
                    i--;
                      }// dlete unbalan )))
             }

        }
        for (StringBuilder p : sb) {
            System.out.print(p+" " );
        }
        for (int j = 0; j < sb.length; j++) {
            if (sb[j] != null && sb[j].toString().equals("(")) {
                s.deleteCharAt(j-(g++) );
            }
        }//delete unbal ((((
              return s;

      }
*/