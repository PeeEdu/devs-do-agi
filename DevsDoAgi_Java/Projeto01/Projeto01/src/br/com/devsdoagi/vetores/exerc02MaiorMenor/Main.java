package br.com.devsdoagi.vetores.exerc02MaiorMenor;

public class Main {
    public static void main(String[] args) {
        double[] prices = {10.5, 20.0, 15.3, 7.8, 5.2, 30.0, 25.9, 18.7, 12.1, 9.6};
        System.out.println("Maior preço: " + maiorPreco(prices) + " Menor preço: " + menorPreco(prices));
    }

    public static double maiorPreco(double[] prices) {
        double maiorPreco = prices[0];

        for (double price : prices) {
            if (price > maiorPreco) {
                maiorPreco = price;
            }
        }
        return maiorPreco;
    }

    public static double menorPreco(double[] prices) {
        double menorPreco = prices[0];

        for (double price : prices) {
            if (price < menorPreco) {
                menorPreco = price;
            }
        }
        return menorPreco;
    }
}
