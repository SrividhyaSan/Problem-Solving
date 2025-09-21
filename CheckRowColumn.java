package StudyOpedia;

public class CheckRowColumn {
    public static void main(String[] args) {
        int n = 3;
        int[][] a = {
                {3, 2, 0},
                {4, 2, 3},
                {2, 3, 1}
        };
  System.out.print(checkgrid(a,n));
}

    public static boolean checkgrid(int[][]a,int n){
        for(int i=0;i<n;i++){
            if(!isvalid(a[i],n)){
                return false;
            }
        }
        // return true;
        for(int i=0;i<n;i++){
            int[] c=new int[n];
            for(int j=0;j<n;j++){
                c[j]=a[j][i];
            }
            if(!isvalid(c,n)){
                return false;
            }
        }
        return true;
    }
    public static boolean isvalid(int[]g,int n){
        boolean [] seen=new boolean[n+1];
        for(int num:g){
            if(num<1 ||num>n ||seen[num]){
                return false;
            }
            seen[num]= true;
        }
        return true;
    }
}