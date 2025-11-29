package org.example;

import java.util.Random;
import java.util.Scanner;

public class Task5 {
    public static void Task5Run() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Введіть розмір квадратної матриці: ");
        int n = sc.nextInt();

        int[][] m = new int[n][n];

        System.out.println("Матриця:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = rand.nextInt(50);
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nТранспонована матриця:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(m[j][i] + " ");
            }
            System.out.println();
        }
    }
}
