package StudyOpedia;

public class XOpattern {
    public static void main(String[] args) {
        int n = 6, m =8,p=m;
        // char[][] g = new char[n][m];
        int[][] g = new int[n][m];
        // grid(0, 0, 0, n, m, 'X', g);
        grid(0, 0, 0, n, m, p-2, g);

        // Print the final grid
        for (int[] row : g) {
            for (int ch : row)
                System.out.print(ch + " ");
            System.out.println();
        }
    }
    public static void grid(int x, int y, int k, int n, int m, int  ch, int[][] g) {
        if (n <= 0 || m <= 0) return; //or if(i==n-1 && j==m-1 && j==m/2 && i==n/2) return; Base case for stopping recursion
        //recursion stops when the dimensions become zero or negative
        for (int i = x; i < n; i++) {
            for (int j = y; j < m; j++) {
                if (i == k || j == k || i == n - 1 || j == m - 1) {
                    g[i][j] = ch;
                }
            }
        }
        // Recursively reduce the grid size while alternating characters
        // grid(x + 1, y + 1, k + 1, n - 1, m - 1, ch == 'X' ? 'O' : 'X', g);
                grid(x + 1, y + 1, k + 1, n - 1, m - 1, --ch, g);

    }
}
