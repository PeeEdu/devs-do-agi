package br.com.devsdoagi.vetores.exerc01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double[] prices = new double[10];
        System.out.println("Digite 10 preços: ");
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 10; i++) {
            prices[i] = sc.nextDouble();
        }

        System.out.println("Metodo 1: " + findFirstThreeDayUptrend(prices));
        System.out.println("Metodo 2: " + uptrendIndices(prices));
        System.out.println("Metodo 3: " + allUptrends(prices));

        sc.close();
    }


    public static String findFirstThreeDayUptrend(double[] prices) {
        for (int i = 0; i <= prices.length - 3; i++) {
            if (prices[i] < prices[i + 1] && prices[i + 1] < prices[i + 2]) {
                return ("Esse preços apresentam um crescimento de 3 dias seguidos: " + prices[i] + " -> " + prices[i + 1] + " -> " + prices[i + 2]);
            }
        }
        return ("Os preços não apresentaram um crescimento de 3 dias seguidos.");
    }

    public static String uptrendIndices(double[] prices) {
        int start = 0;
        int count = 1;

        for (int i = 0; i < prices.length - 1; i++) {
            count = prices[i] < prices[i + 1] ? count + 1 : 1;
            start = count == 1 ? i + 1 : start;
            if (count >= 3) {
            }
            return "Índices da primeira tendência de alta: " + (start) + ", " + (start + 1) + ", " + (start + 2);
        }

        return "Nenhuma tendência de alta com pelo menos 3 dias consecutivos foi encontrada.";
    }

    public static String allUptrends(double[] prices) {
        StringBuilder result = new StringBuilder();
        int start = 0, count = 1;

        for (int i = 0; i < prices.length; i++) {
            boolean end = (i == prices.length - 1);
            boolean uptrend = !end && prices[i] < prices[i + 1];

            if (uptrend) {
                count++;
            } else {
                if (count >= 3) {
                    result.append("Tendência de alta: ");
                    for (int j = start; j <= i; j++) {
                        result.append(j + 1);
                        if (j < i) result.append(" → ");
                    }
                    result.append("\n");
                }
                start = i + 1;
                count = 1;
            }
        }

        if (result.isEmpty()) {
            return "Nenhuma tendência de alta com pelo menos 3 dias consecutivos foi encontrada.";
        }

        return result.toString();
    }

}
