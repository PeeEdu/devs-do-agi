package br.com.devsdoagi.matrizes.exerc02;

public class Main {
    public static void main(String[] args) {
        double [][] matrix = {
                { 1000, 2, 3 },
                { 412, 5, 6 },
                { 7, 800, 9 },
                { 10, 11, 12 }
        };

        double max = findMaxValue(matrix);
        System.out.println("Maior valor: " + max);
    }
    public static double findMaxValue(double[][] matrix) {
        double max = matrix[0][0];
        for (double[] doubles : matrix) {
            for (double aDouble : doubles) {
                if (aDouble > max) {
                    max = aDouble;
                }
            }
        }
        return max;
    }
}
