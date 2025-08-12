package br.com.devsdoagi.matrizes.exerc01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double[][] matrix = new double[2][2];

        fillMatrix(matrix);
        double totalSum = calcTotalSum(matrix);
        System.out.println(totalSum);
    }

    public static void fillMatrix(double[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Digite o valor da receita e valores de " + (i) + " e " + (j));
                matrix[i][j] = sc.nextDouble();
            }
        }
    }

    public static double calcTotalSum(double[][] matrix) {
        double sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                sum += matrix[i][j];
            }
        }
        return sum;
    }
}
