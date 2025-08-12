package br.com.devsdoagi.inicioJava.exerc05;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double note;
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a nota do aluno: ");
        note = sc.nextDouble();

        String result = (note >= 6) ?
                "Aprovado"
                : (note >= 4) ? "Exame"
                : "Reprovado";

        System.out.println(result);
    }
}
