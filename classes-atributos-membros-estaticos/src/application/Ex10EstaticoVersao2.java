package application;

import java.util.Locale;
import java.util.Scanner;

import util.CalculatorInstancia;

/**
 * Membros estáticos — VERSÃO 2: classe Calculator com membros de INSTÂNCIA.
 *
 * É preciso criar um objeto (new) para usar os métodos.
 * Repare: calc1 e calc2 dão SEMPRE o mesmo resultado. Os cálculos não
 * dependem do objeto -> é um sinal de que deveriam ser estáticos (Versão 3).
 *
 * Exemplo de entrada:  3.0
 */
public class Ex10EstaticoVersao2 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        CalculatorInstancia calc = new CalculatorInstancia();

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        double c = calc.circumference(radius);
        double v = calc.volume(radius);

        System.out.printf("Circumference: %.2f%n", c);
        System.out.printf("Volume: %.2f%n", v);
        System.out.printf("PI value: %.2f%n", calc.PI);

        // Duas calculadoras diferentes, mesmos resultados:
        CalculatorInstancia calc1 = new CalculatorInstancia();
        CalculatorInstancia calc2 = new CalculatorInstancia();
        System.out.println();
        System.out.printf("calc1.circumference(3.0) = %.2f%n", calc1.circumference(3.0));
        System.out.printf("calc2.circumference(3.0) = %.2f%n", calc2.circumference(3.0));

        sc.close();
    }
}
