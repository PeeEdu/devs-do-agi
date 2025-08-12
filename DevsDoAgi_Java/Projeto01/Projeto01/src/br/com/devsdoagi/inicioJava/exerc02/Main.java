package br.com.devsdoagi.inicioJava.exerc02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int number;
        String result;

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        number = sc.nextInt();

        result = (number % 2 == 0) ?
                "O número digitado: " + number + " é par." :
                "O número digitado: " + number + " é impar.";

        System.out.println(result);
    }
}
