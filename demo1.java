package StudyOpedia;
import java.util.ArrayList;

public class demo1 {
public static void main(String [] args) { 
	int a[]= {9,6}, n=a.length,i,j; // 9,9,6,3  5,7,8,9
	int b[]= {6,7,8,9}, m=b.length;
	char a1;	 
ArrayList<Integer> c= new ArrayList<>();
if(a[0]<a[1])  {
	a1='i';
	i=0; j=m-1;}
else
	{a1='d';
i=n-1;j=0;}
//!c.contains(c.get(i)) && !c.contains(c.get(j))
	while((i<n&& i>=0) && (j<m && j>=0)  ) {
		if(a[i]<b[j]&& c.indexOf(a[i])==-1 ) {
			c.add(a[i]);
			i= a1=='i'? i+1 :i-1;
		}
		else if (a[i]>=b[j] && c.indexOf(b[j])==-1){
			c.add(b[j]);
			j= a1=='i' ? j-1 :j+1;
		}
		else if (c.indexOf(b[j])!=-1)
			j= a1=='i' ? j-1 :j+1;
		else//		else if(c.indexOf(a[i])!=-1 ) 
			i= a1=='i'? i+1 :i-1;
 
}	

	while(i<n&& i>=0 && c.indexOf(a[i])==-1) {
		c.add(a[i]);
		i= a1=='i'? i+1 :i-1;
	}
	while(j<m && j>=0 &&  c.indexOf(b[j])==-1) {
		c.add(b[j]);
		j= a1=='i' ? j-1 :j+1;
	}
	for(int p : a)
	System.out.print(p+" ");
	System.out.println();
	for(int p : b)
		
		System.out.print(p+" ");	System.out.println();

	System.out.println("op: "+c);

}

}
//zoho ---Remove  vowel , a-A, A-a
//int n;
//String a ="azoHoCor";
//n=a.length();
//StringBuilder s = new StringBuilder();
//for(int i=0;i<n;i++) {
//	if(a.charAt(i)!='a' && a.charAt(i)!='e' && a.charAt(i)!='i' && a.charAt(i)!='o'&&a.charAt(i)!='u'&&a.charAt(i)!='A'&&
//	a.charAt(i)!='E'&&a.charAt(i)!='I'&&a.charAt(i)!='O'&&a.charAt(i)!='U')
//	{
//		s.append('#');
//		if(a.charAt(i)<97) {
//			s.append((char)(a.charAt(i)+32));
//		}
//		else 
//			s.append((char)(a.charAt(i)-32));
//		
//	}
//}
//
//System.out.println(s);
//System.out.println( ('B'+32));
//
//System.out.println((char)('B'+32));
