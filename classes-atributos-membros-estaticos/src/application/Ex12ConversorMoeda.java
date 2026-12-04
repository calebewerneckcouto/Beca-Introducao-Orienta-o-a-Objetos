package application;

import java.util.Locale;
import java.util.Scanner;

import util.CurrencyConverter;

/**
 * Exercício de fixação (membros estáticos).
 *
 * Ler a cotação do dólar e quantos dólares serão comprados.
 * Mostrar quanto será pago em reais, com 6% de IOF sobre o valor em dólar.
 * A classe CurrencyConverter é responsável pelos cálculos.
 *
 * Exemplo de entrada:  3.10  200.00
 * Saída:  Amount to be paid in reais = 657.20
 */
public class Ex12ConversorMoeda {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("What is the dollar price? ");
        double dollarPrice = sc.nextDouble();
        System.out.print("How many dollars will be bought? ");
        double amount = sc.nextDouble();

        double result = CurrencyConverter.dollarToReal(amount, dollarPrice);
        System.out.printf("Amount to be paid in reais = %.2f%n", result);

        sc.close();
    }
}
