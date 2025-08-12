package br.com.devsdoagi.inicioJava.exerc01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        long number;
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        number = sc.nextLong();

        String resultado = (number > 0) ?
                "Número digitado: " + number + " é positivo" :
                (number < 0) ? "Número digitado: " + number + " é negativo" :
                        "o número digitado: " + number + " é zero";

        System.out.printf(resultado);
    }
}
