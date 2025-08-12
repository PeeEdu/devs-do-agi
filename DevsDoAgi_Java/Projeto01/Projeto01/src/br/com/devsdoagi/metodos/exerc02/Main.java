package br.com.devsdoagi.metodos.exerc02;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BigDecimal initialCapta;
        BigDecimal anualTax;
        int years;

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor inicial da captal: R$");
        initialCapta = sc.nextBigDecimal();
        System.out.print("Digite a taxa anual: %");
        anualTax = sc.nextBigDecimal().divide(new BigDecimal(100), 10, RoundingMode.HALF_UP);
        System.out.print("Digite o número de anos: ");
        years = sc.nextInt();

        System.out.println("O valor final da capta em " + years + " anos é: R$" + SumSimpleTax(initialCapta, anualTax, years).setScale(2, RoundingMode.HALF_UP));
    }

    public static BigDecimal SumSimpleTax(BigDecimal initialCapta, BigDecimal anualTax, int years) {
        return initialCapta.multiply(BigDecimal.ONE.add(anualTax.multiply(new BigDecimal(years))));
    }
}