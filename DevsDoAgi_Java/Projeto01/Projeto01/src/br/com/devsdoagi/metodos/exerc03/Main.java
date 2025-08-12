package br.com.devsdoagi.metodos.exerc03;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        BigDecimal day1;
        BigDecimal day2;

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor do primeiro dia: R$");
        day1 = sc.nextBigDecimal();
        System.out.print("Digite o valor do segundo dia: R$");
        day2 = sc.nextBigDecimal();

        System.out.println("O percentual de crescimento foi de " + calculatePercentageGrowth(day1, day2) + "%");
    }

    public static BigDecimal calculatePercentageGrowth(BigDecimal day1, BigDecimal day2) {
        return day2.subtract(day1).divide(day1, 2, RoundingMode.HALF_UP).multiply(new BigDecimal(100));
    }

}
