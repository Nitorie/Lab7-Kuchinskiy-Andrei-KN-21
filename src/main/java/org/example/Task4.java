package org.example;

import java.util.Random;
import java.util.Scanner;

public class Task4 {

    public static void Task4Run() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Введіть розмір матриці: ");
        int n = sc.nextInt();

        int[][] m = new int[n][n];

        System.out.println("Матриця:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = rand.nextInt(20);
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }

        System.out.print("Введіть рядок: ");
        int r = sc.nextInt();
        System.out.print("Введіть стовпець: ");
        int c = sc.nextInt();

        int[][] minor = getMinor(m, r, c);

        System.out.println("Мінор:");
        for (int i = 0; i < minor.length; i++) {
            for (int j = 0; j < minor[i].length; j++) {
                System.out.print(minor[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int[][] getMinor(int[][] m, int row, int col) {
        int n = m.length;
        int[][] res = new int[n - 1][n - 1];

        int rr = 0;
        for (int i = 0; i < n; i++) {
            if (i == row) continue;
            int cc = 0;
            for (int j = 0; j < n; j++) {
                if (j == col) continue;

                res[rr][cc] = m[i][j];
                cc++;
            }
            rr++;
        }
        return res;
    }
}
