package br.com.devsdoagi.inicioJava.exerc04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int value;
        int media;

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor: ");
        value = sc.nextInt();
        System.out.print("Digite a média: ");
        media = sc.nextInt();

        double result = (value * 100.0) / media;

        System.out.printf("O valor %d se aproxima da media em %.2f%%. ", value, result);
    }
}
