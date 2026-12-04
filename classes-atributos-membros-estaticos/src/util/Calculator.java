package util;

/**
 * VERSÃO 3 da calculadora: membros ESTÁTICOS.
 *
 * Membros estáticos (ou "membros de classe"):
 *   - fazem sentido independentemente de objetos;
 *   - são chamados pelo próprio nome da classe: Calculator.volume(3.0)
 *   - aplicações comuns: classes utilitárias (como Math) e constantes.
 *
 * Os valores dos cálculos não mudam para calculadoras diferentes,
 * por isso faz sentido serem estáticos.
 */
public class Calculator {

    public static final double PI = 3.14159;

    // Construtor privado: impede "new Calculator()",
    // já que a classe só tem membros estáticos.
    private Calculator() {
    }

    public static double circumference(double radius) {
        return 2.0 * PI * radius;
    }

    public static double volume(double radius) {
        return 4.0 * PI * radius * radius * radius / 3.0;
    }
}
