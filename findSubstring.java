package StudyOpedia;

import java.util.Scanner;

public class findSubstring {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        String s = sn.nextLine();
        String[][] grid = new String[5][5];

        // Fill the grid with characters from the string or spaces
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                grid[i][j] = (i * 5 + j < s.length()) ? String.valueOf(s.charAt(i * 5 + j)) : " ";
            }
        }

        // Print the grid
        printGrid(grid);

        // Search for "TOO"
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (grid[i][j].equals("T")) {
                    checkDirections(grid, i, j);
                }
            }
        }
    }

    private static void printGrid(String[][] grid) {
        for (String[] row : grid) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    private static void checkDirections(String[][] grid, int i, int j) {
        // Check for "O" in the specified directions
        int[][] directions = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}}; // Down, Right, Up, Left
        for (int[] dir : directions) {
            int countO = 0;
            for (int step = 1; step <= 2; step++) {
                int newRow = i + dir[0] * step;
                int newCol = j + dir[1] * step;

                // Check boundaries
                if (newRow < 0 || newRow >= 5 || newCol < 0 || newCol >= 5) {
                    break;
                }
                if (grid[newRow][newCol].equals("O")) {
                    countO++;
                } else {
                    break;
                }
            }
            if (countO == 2) {
                System.out.println("<" + (j) + "," + (i + dir[0] * 2) + ">");
            }
        }
    }
}

//package StudyOpedia;
//
//import java.util.*;
//
//public class findSubstring {
//    public static void main(String[] args) {
//        Scanner sn = new Scanner(System.in);
//        String s = sn.nextLine();
//        int n = s.length();
//        int k = 0;
//        int st = -1, ed = -1; // Initialize to -1 to indicate no position found
//        String a[][] = new String[5][5];
//
//        // Fill the grid with characters from the string or spaces
//        for (int i = 0; i < 5; i++) {
//            for (int j = 0; j < 5; j++) {
//                a[i][j] = (k < n) ? String.valueOf(s.charAt(k++)) : " ";
//            }
//        }
//        // Print the grid
//        for (int i = 0; i < 5; i++) {
//            for (int j = 0; j < 5; j++) {
//                System.out.print(a[i][j] + " ");
//            }
//            System.out.println();
//        }
//
//        // Search for "TOO"
//        for (int i = 0; i < 5; i++) {
//            for (int j = 0; j < 5; j++) {
//                if (a[i][j].equals("T")) {
//                    System.out.println("i,j in T: " + i + " " + j);
//
//                    // Check vertical downwards
//                    if (i + 2 < 5 && a[i + 1][j].equals("O") && a[i + 2][j].equals("O")) {
//                        st = j; 
//                        ed = i + 2; 
//                        System.out.println("<" + st + "," + ed + ">");
//                    }
//
//                    // Check vertical upwards
//                    if (i - 2 >= 0 && a[i - 1][j].equals("O") && a[i - 2][j].equals("O")) {
//                        st = j; 
//                        ed = i - 2; 
//                        System.out.println("<" + st + "," + ed + ">");
//                    }
//
//                    // Check horizontal right
//                    if (j + 2 < 5 && a[i][j + 1].equals("O") && a[i][j + 2].equals("O")) {
//                        st = j; 
//                        ed = j + 2; 
//                        System.out.println("<" + st + "," + ed + ">");
//                    }
//
//                    // Check horizontal left
//                    if (j - 2 >= 0 && a[i][j - 1].equals("O") && a[i][j - 2].equals("O")) {
//                        st = j; 
//                        ed = j - 2; 
//                        System.out.println("<" + st + "," + ed + ">");
//                    }
//                }
//            }
//        }
//    }
//}
