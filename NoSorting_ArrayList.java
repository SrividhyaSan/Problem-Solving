import java.util.ArrayList;

public class NoSorting_ArrayList {
    public static void main(String [] args) {
        int a[]={3,6,9,9},b[]={10,9,9,9,5},n=a.length-1,m=b.length-1;
        ArrayList<Integer> c=new ArrayList<>();
        char o;
        o=(a[0]<a[n]) ? 'i' : 'd';
        int i= o=='i' ? 0:n;
        int j= o=='d' ? 0:m;
        System.out.println(o+" "+i+" "+j);
        System.out.println(a[i]<b[j] &&!(c.contains(a[i])));
        while((i>=0&& j>=0)&& (i<=n&& j<=m)){
            if((a[i]<b[j])&&!(c.contains(a[i]))){
                c.add(a[i]);
                i= (o=='i') ? i+1:i-1;
            }
            else if (a[i]>=b[j]&&(!c.contains(b[j]))){
                c.add(b[j]);
                j= o=='i' ? j-1:j+1;        //System.out.println(i+" j va"+j);

            }
            else if (c.contains(b[j])){
                j= o=='i' ? j-1:j+1;
            }
            else if (c.contains(a[j])){
                i= o=='d' ? i-1:i+1;
            }
        }
        while(i>=0&& i<=n){
            c.add(a[i]);
            i= o=='d' ? i-1:i+1;
        }
        while(j>=0&&j<=m){                c.add(b[j]);

            j= o=='i' ? j-1:j+1;
        }
        System.out.println("res"+c);

//        int a[]= {9,6}, n=a.length,i,j; // 9,9,6,3  5,7,8,9
//        int b[]= {6,7,8,9}, m=b.length;
//        char a1;
//        ArrayList<Integer> c= new ArrayList<>();
//        if(a[0]<a[1])  {
//            a1='i';
//            i=0; j=m-1;}
//        else
//        {a1='d';
//            i=n-1;j=0;}
////!c.contains(c.get(i)) && !c.contains(c.get(j))
//        while((i<n&& i>=0) && (j<m && j>=0)  ) {
//            if(a[i]<b[j]&& c.indexOf(a[i])==-1 ) {
//                c.add(a[i]);
//                i= a1=='i'? i+1 :i-1;
//            }
//            else if (a[i]>=b[j] && c.indexOf(b[j])==-1){
//                c.add(b[j]);
//                j= a1=='i' ? j-1 :j+1;
//            }
//            else if (c.indexOf(b[j])!=-1)
//                j= a1=='i' ? j-1 :j+1;
//            else//		else if(c.indexOf(a[i])!=-1 )
//                i= a1=='i'? i+1 :i-1;
//
//        }
//
//        while(i<n&& i>=0 && c.indexOf(a[i])==-1) {
//            c.add(a[i]);
//            i= a1=='i'? i+1 :i-1;
//        }
//        while(j<m && j>=0 &&  c.indexOf(b[j])==-1) {
//            c.add(b[j]);
//            j= a1=='i' ? j-1 :j+1;
//        }
//        for(int p : a)
//            System.out.print(p+" ");
//        System.out.println();
//        for(int p : b)
//
//            System.out.print(p+" ");	System.out.println();
//
//        System.out.println("op: "+c);

    }

}