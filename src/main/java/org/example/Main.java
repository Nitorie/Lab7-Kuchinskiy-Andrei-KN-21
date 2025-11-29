package org.example;

public class Main {
    public static void main(String[] args) {

        int[][] pyramid = {
                {1},
                {2, 3},
                {4, 5, 6},
                {7, 8, 9, 10} };

        System.out.println("Піраміда у звичайному порядку:");
        for (int i = 0; i < pyramid.length; i++) {
            for (int j = 0; j < pyramid[i].length; j++) {
                System.out.print(pyramid[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nПіраміда у зворотньому порядку:");
        for (int i = pyramid.length - 1; i >= 0; i--) {
            for (int j = pyramid[i].length - 1; j >= 0; j--) {
                System.out.print(pyramid[i][j] + " ");
            }
            System.out.println();
        }
        Task2.Task2Run();
        Task3.Task3Run();
        Task4.Task4Run();
        Task5.Task5Run();
    }
}