package util;

/**
 * VERSÃO 2 da calculadora: membros de INSTÂNCIA.
 *
 * Funciona, mas precisa criar um objeto (new) para usar,
 * mesmo que os cálculos não mudem de uma calculadora para outra.
 * Cada objeto guarda sua própria cópia de PI — desnecessário.
 */
public class CalculatorInstancia {

    public final double PI = 3.14159;   // final = constante (não pode mudar)

    public double circumference(double radius) {
        return 2.0 * PI * radius;
    }

    public double volume(double radius) {
        return 4.0 * PI * radius * radius * radius / 3.0;
    }
}
