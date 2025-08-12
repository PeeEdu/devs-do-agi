package br.com.devsdoagi.metodos.exerc05;

import java.util.Scanner;

public class Main {
    public static String compareActive(double active1, double active2){
        return (active1 > active2) ? "Ativo 1" :
                (active1 < active2) ? "Ativo 2" : "Ativos iguais";
    }

    public static void main(String[] args) {
        double active1;
        double active2;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor de um ativo em %: ");
        active1 = sc.nextDouble();
        System.out.println("Digite o valor de outro ativo em %: ");
        active2 = sc.nextDouble();

        System.out.println("O ativo com maior valor de rendimento é: " + compareActive(active1, active2));
    }
}
