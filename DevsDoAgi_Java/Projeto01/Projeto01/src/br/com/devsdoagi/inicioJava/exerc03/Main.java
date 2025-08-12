package br.com.devsdoagi.inicioJava.exerc03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double weight, height, imc;
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o peso: ");
        weight = sc.nextDouble();
        System.out.print("Digite a altura: ");
        height = sc.nextDouble();

        imc = weight / Math.pow(height, 2);

        String resultado = imc < 18.5 ? "Abaixo do peso" :
                           imc < 25 ? "Peso normal" :
                           imc < 30 ? "Sobrepeso" :
                           imc < 40 ? "Obesidade" :
                                     "Obesidade Grave";
        System.out.printf(resultado + ": %.2f%n", imc);
    }
}
