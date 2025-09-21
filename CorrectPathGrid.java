package StudyOpedia;

public class CorrectPathGrid {
    public static void main(String[] args) {
        int a[][] = { {0,1,2,3},
                {6,5,6,7},
                {8,6,10,11}};
        int b[] = {1,5,6,9};
        boolean ck=false;
        outerLoop:
        for(int i = 0; i < a.length; i++){
            for(int j = 0; j < a[i].length; j++){
                if(a[i][j] == b[0] && checkgrid(a, b, i, j, 1)){
                    ck = true;
                    break outerLoop;  // Stop searching once found
                }
            }
        }
        System.out.println(ck ? "valid" : "invalid");
    }

    private static boolean checkgrid(int [][]a,int[]b ,int i,int j,int p) {
        //        int a[][] = { {0,1,2,3},
        //                      {6,5,6,7},
        //                      {8,6,10,11}};
        //        int b[] = {1,5,6,2};
        if(p==b.length)  return true;
        int [][]dir={{0,1},{0,-1},{1,0},{-1,0}};
        for(int [] d:dir){
            int n=i+d[0], m=j+d[1];
            if(n>-1 && n<a.length && m>-1 && m<a[i].length && a[n][m]==b[p]){
                if (checkgrid(a,b,n,m,p+1)) return true;
            }
        }
        return false;
    }
}
//    static int[][] directions = {{1,0}, {-1,0}, {0,1}, {0,-1}};
//
//    public static void main(String[] args) {
//        int a[][] = { {0,1,2,3},
//                     {6,5,6,7},
//                     {8,6,10,11}};
//        int b[] = {1,5,6,3};
//
//        System.out.println(isValidPath(a, b) ? "valid" : "invalid");
//    }
//
//    public static boolean isValidPath(int[][] a, int[] b) {
//        int n = a.length, m = a[0].length;
//
//        // Find first occurrence of b[0]
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < m; j++) {
//                if (a[i][j] == b[0]) {
//                    if (dfs(a, b, i, j, 0)) return true;
//                }
//            }
//        }
//        return false;
//    }
//
//    private static boolean dfs(int[][] a, int[] b, int i, int j, int index) {
//        if (index == b.length - 1) return true; // Found sequence
//
//        int temp = a[i][j];
//        a[i][j] = -1; // Temporarily mark visited
//
//        for (int[] dir : directions) {
//            int ni = i + dir[0], nj = j + dir[1];
//
//            if (ni >= 0 && nj >= 0 && ni < a.length && nj < a[0].length && a[ni][nj] == b[index + 1]) {
//                if (dfs(a, b, ni, nj, index + 1)) {
//                    return true;
//                }
//            }
//        }
//
//        a[i][j] = temp; // Restore original value (backtrack)
//        return false;
//    }
//}
