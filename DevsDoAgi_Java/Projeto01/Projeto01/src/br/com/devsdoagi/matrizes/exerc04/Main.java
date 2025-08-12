package br.com.devsdoagi.matrizes.exerc04;

public class Main {
    public static void main(String[] args) {
        double [][] matrix = {
                {1000, 2, 3},
                {412, 5, 6},
        };

        double[] minPerProduct = findLowestPricePerProduct(matrix);

        for (int i = 0; i < minPerProduct.length; i++) {
            System.out.println("Menor valor do produto " + (i + 1) + ": " + minPerProduct[i]);
        }
    }

    public static double[] findLowestPricePerProduct(double[][] matrix) {
        double[] lowestPerProduct = new double[matrix[0].length];
        for (int j = 0; j < matrix[0].length; j++) {
            double lowest = matrix[0][j];

            for (int i = 1; i < matrix.length; i++) {
                if (matrix[i][j] < lowest) {
                    lowest = matrix[i][j];
                }
            }
            lowestPerProduct[j] = lowest;
        }

        return lowestPerProduct;
    }

}
