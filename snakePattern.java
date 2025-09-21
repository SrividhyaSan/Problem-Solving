package StudyOpedia;

public class snakePattern {
	public static void main(String []agr) {
		int n=4,k=n;
		for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=n; j++) {
               System.out.print(k+" ");
           	if(i%2!=0) k--; else k++;        //SnakePattern
                }
               	if(i%2!=0) k=k+n+1; else k=k+n-1;
            System.out.println();
            }
//		String s ="ZohoCorporation";
//		int n=s.length(),k=0;
//		for(int i=0;i<n;i++) {
//			for(int j=0;j<n;j++) {
//				if(i==j) {
//					System.out.print(s.charAt(k++)+" ");
//				}
//				else if(i+j==n-1)
//					System.out.print(s.charAt(i));
//				else
//					System.out.print(" ");
//			}
//			System.out.println();
//		}
	}

}
