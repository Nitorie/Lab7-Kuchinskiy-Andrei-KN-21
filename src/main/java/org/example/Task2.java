package org.example;
import java.util.Random;

public class Task2 {
    public static void Task2Run() {
        Random rand = new Random();

        double[][] arr = new double[4][4];

        // заповнюємо випадковими числами
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = rand.nextDouble(100);
            }
        }

        System.out.println("Масив:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {

                if (i % 2 == 1 || j % 2 == 1) {
                    arr[i][j] = Math.sqrt(arr[i][j]);
                }

                System.out.printf("%.2f ", arr[i][j]);
            }
            System.out.println();
        }
    }
}
