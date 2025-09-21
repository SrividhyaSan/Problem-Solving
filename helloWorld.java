package StudyOpedia;
import java.util.*;
public class helloWorld {
	public static void main(String []args) {
		//int a[]= {3,6,9,9},b[]={9,8,7,5};
		int a[]= {11,6,4},b[]={5,17,21};
				int n1=a.length,n2=b.length,aid,bid,k=0;
				char ai='i',bi='i';
				if(a[0]>a[n1-1]) {
					aid=n1-1;
					bid=0;
					ai='d';
				}
				else {
					aid=0;
					bid=n2-1;
					bi='d';
				}
		        Set<Integer> c = new LinkedHashSet<>();
		while((aid>=0)&& (aid<n1)&&(bid>=0) &&(bid<n2)){
			if ((a[aid] > b[bid]) ) {
			c.add(b[bid]);			
			System.out.println("c1: "+c);
				bid= (bi!='d')? ++bid : --bid;

			}
			else {
				c.add(a[aid]);
				System.out.println("c2: "+c);				
				aid= (ai!='d')? ++aid : --aid;
			}
		}		
		while((aid>=0)&& (aid<n1)){
			c.add(a[aid]);
			aid= (ai!='d')? ++aid : --aid;	
		}
		while((bid>=0) &&(bid<n2)){
			c.add(b[bid]);
			bid= (bi!='d')? ++bid : --bid;
		}
			System.out.print("c: "+c);
	}

}
