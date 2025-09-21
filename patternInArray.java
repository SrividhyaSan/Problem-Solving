package StudyOpedia;

public class patternInArray {
    public static void main(String[] args) {
        int n=5,k=0,m=2*n;
        String a[][]=new String[n][m];
        for(int i=0;i<n;i++){
            k++; int j=0;
            while(j<m){
                if(j==n-k){
                    for(int p=0;p<k; p++){
                        a[i][j++]="* ";
                        a[i][j++]="  ";
                    }
                }
                else a[i][j++]="  ";
            }
        }
//        for(int i=0;i<m;i++){
//            for(int j=n-1;j>-1;j--){
//                System.out.print(a[j][i]);
//            }
//            System.out.println();
//        }
        for (int i = 0; i < n; i++) {
            for(int j=0;j<2*n;j++){
                System.out.print(a[i][j]);
            }
            System.out.println();
        }

    }
}
/* int n=5,m=2*n;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i>=j && i+j<m-1 && ((i%2==0 && j%2==0) || (i%2==1 && j%2==1) ) ){ //i+j<m-1 or i+j<=m-2
                    System.out.print("* ");
                }
                else  System.out.print("  ");
            }
            System.out.println();
        }
    }
}*/