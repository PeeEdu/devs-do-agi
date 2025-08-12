package br.com.devsdoagi.matrizes.exerc03;

public class Main {
    public static void main(String[] args) {
        double [][] matrix = {
                { 1000, 2},
                { 412, 5 },
                { 7, 800 },
        };
        double totalSum = calcTotalSum(matrix);
        System.out.println(" Soma total: " + totalSum);

        double[] mediaPerClient = calcMediaPerClient(matrix);

        for (int i = 0; i < mediaPerClient.length; i++) {
            System.out.println("Media do cliente " + (i + 1) + ": " + mediaPerClient[i]);
        }
    }

    public static double calcTotalSum(double[][] matrix) {
        double totalSum = 0;
        for (double[] doubles : matrix) {
            for (double aDouble : doubles) {
                totalSum += aDouble;
            }
        }
        return totalSum;
    }

    public static double[] calcMediaPerClient(double[][] matrix) {
        double[] mediaPerClient = new double[matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            double sum = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                sum += matrix[i][j];
            }
            mediaPerClient[i] = sum / matrix[i].length;
        }
        return mediaPerClient;
    }
}
