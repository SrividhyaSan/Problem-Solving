package StudyOpedia;
import java.util.*;
public class NoArrangeNoSet {

	public static void main(String [] argd) {
		int a[]= {3,3,6,9},b[]= {8,7,5,3},i,j;
		char as='i';
		ArrayList<Integer> c= new ArrayList<>();
		as=(a[0]>a[a.length-1]) ? 'd' :'i';
		if(as=='i') {
			i=0;j=b.length-1;
		}
		else {
			j=0; i=a.length-1;
		}
		System.out.println("i j :"+i +" "+j);

		while((i>=0 && i<a.length) &&( j>=0 && j<b.length)) {
			System.out.println("i 3 j :"+i +" "+j);
			if(a[i]>b[j] && c.indexOf(b[j])==-1) {
				c.add(b[j]);
				j= as=='i' ? j-- :j++;			
			}
			else if (a[i]<=b[j] && c.indexOf(a[i])==-1) {
				c.add(a[i]);
				i= as=='i' ? i++ :i--;
			}
			else if (c.indexOf(a[i])!=-1)
				i= as=='i'? i++ : i-- ;
			else j= as=='i'? j-- :j++;
		}
//		while((i>=0 && i<a.length-1 )|| (j>=0 && j<b.length-1)) {
//			if (i>=0 && i<a.length-1 ) {
//				c.add(a[i]);
//				i= as=='i'? i++ : i-- ;
//			}
//			else if (j>=0 && j<b.length-1){
//				c.add(b[j]);
//				j= as=='i' ? j-- :j++;		
//			}
//		}
		System.out.println("res: "+c);
	}
}
