package br.com.devsdoagi.vetores.exerc03VariacaoPreco;

public class Main {
    public static void main(String[] args) {
        double[] prices = {100, 102, 104, 110, 100};
        for (double variacao : variacaoDia(prices)) {
            System.out.println("variacao dia: " + variacao);
        }
    }

    public static double[] variacaoDia(double[] prices) {
        double[] variacao = new double[prices.length - 1];
        int i = 0;
        for (double price : prices) {
            if (i > 0) {
                variacao[i - 1] = ((price - prices[i - 1]) / prices[i - 1]) * 100;
            }
            i++;
        }
        return variacao;
    }
}
