package br.com.devsdoagi.metodos.exerc04;

import java.util.Scanner;

public class Main {
    public static double[] calulateMovingAverage(double[] price, int interval) {
        int lengthResult = price.length - interval + 1;
        double[] averageMoving = new double[lengthResult];

        for (int i = 0; i < lengthResult; i++) {
            double soma = 0.0;
            for (int j = i; j < i + interval; j++) {
                soma += price[j];
            }
            averageMoving[i] = soma / interval;
        }

        return averageMoving;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos preços deseja digitar? ");
        int quantity = sc.nextInt();

        double[] price = new double[quantity];

        System.out.println("Digite os preços:");

        for (int i = 0; i < quantity; i++) {
            price[i] = sc.nextDouble();
        }

        System.out.print("Digite o inervalo da média móvel: ");
        int interval = sc.nextInt();

        double[] averageMoving = calulateMovingAverage(price, interval);

        System.out.print("Médias móveis: ");
        for (double media : averageMoving) {
            System.out.print(media + " ");
        }

        sc.close();
    }
}
