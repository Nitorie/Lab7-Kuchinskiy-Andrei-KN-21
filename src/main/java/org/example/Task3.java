package org.example;

import java.util.Scanner;

public class Task3 {
    public static void Task3Run() {
        Scanner sc = new Scanner(System.in);

        int[][] m = new int[5][5];

        System.out.println("Введіть елементи матриці 5x5:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                m[i][j] = sc.nextInt();
            }
        }

        System.out.println("Визначник матриці = " + det(m));
    }

    static int det(int[][] matrix) {
        int n = matrix.length;

        if (n == 1) return matrix[0][0];

        int result = 0;

        for (int col = 0; col < n; col++) {
            result += Math.pow(-1, col) * matrix[0][col] * det(minor(matrix, 0, col));
        }
        return result;
    }

    // отримання мінора
    static int[][] minor(int[][] mat, int row, int col) {
        int n = mat.length;
        int[][] res = new int[n - 1][n - 1];

        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == row) continue;
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == col) continue;

                res[r][c] = mat[i][j];
                c++;
            }
            r++;
        }
        return res;
    }
}
