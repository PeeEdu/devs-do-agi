package br.com.devsdoagi.metodos.exerc01;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BigDecimal value;
        BigDecimal conversionTax;

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor em reais: R$");
        value = sc.nextBigDecimal();

        System.out.print("Digite a taxa de conversão para dólar: $");
        conversionTax = sc.nextBigDecimal();

        System.out.println("O valor em dólar é: $" + convertCurrency(value, conversionTax));
    }

    public static BigDecimal convertCurrency(BigDecimal value, BigDecimal conversionTax){
        return value.multiply(conversionTax);
    }
}
