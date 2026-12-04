package util;

/**
 * Exercício de fixação (membros estáticos).
 * Converte dólares em reais, somando 6% de IOF sobre o valor em dólar.
 */
public class CurrencyConverter {

    public static final double IOF = 0.06;

    public static double dollarToReal(double amount, double dollarPrice) {
        return amount * dollarPrice * (1.0 + IOF);
    }
}
