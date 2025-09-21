import java.util.HashSet;
import java.util.Set;

public class NoSorting_Set {
public static void main(String[] args) {
    int a[]={2,6,8},b[]={7,5,4,4,3},i,j,n=a.length-1,m=b.length-1;
    char o;
    o=(a[0]<a[n]) ?'i':'d';
    i= o=='i' ? 0:n;
    j= o=='d' ? 0:n;
    Set<Integer> c= new HashSet<Integer>();
    while(i>-1&& i<=n&& j>-1&&j<=m){
        if(a[i]<b[j]){
            c.add(a[i]);
            i= o=='i' ? i+1:i-1;
        }
        else{
            c.add(b[j]);
            j= o=='d' ? j+1:j-1;
        }
    }
    while(i>-1&& i<=n){
        c.add(a[i]);
        i= o=='i' ? i+1:i-1;
    }
    while(j>-1&&j<=m){
        c.add(b[j]);
        j= o=='d' ? j+1:j-1;
    }
    System.out.println(c);
}
}
