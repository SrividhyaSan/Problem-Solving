package StudyOpedia;

public class MakingNowith3_4 {
    public static void main(String[] args) {
       int n=6;
       StringBuilder []a=new StringBuilder[2];
       a[0]= new StringBuilder("3");
       a[1]=new StringBuilder("4");
       StringBuilder []b=new StringBuilder[n];
       b[0]=new StringBuilder("33");
       b[1]=new StringBuilder("34");
       b[2]=new StringBuilder("43");
       b[3]=new StringBuilder("44");
       if(n>4) {
           int i = 5, p = 0, k = 4, j = p, m = 0, x = 4;
           boolean s = false;
           while (i <= n) {
               j=p;
               while (j < k && x<n) {
                       b[x] = new StringBuilder(a[m] + b[j].toString());
                       x++;
                       j++;
                       i++;
               }
               m = m == 0 ? 1 : 0;
               if (!s) {
                   s = true;
               } else if (s && j == k) {
                   p=k;
                   k=k+k*2;
                   s=false;
               }
           }
       }

       for(StringBuilder s: b){
           System.out.print(s+" ");
        }
       System.out.println();
       System.out.println("rsult for " +n+" : "+ b[n-1]);
    }
}
