package application;

import java.util.Locale;
import java.util.Scanner;

import util.Calculator;

/**
 * Membros estáticos — VERSÃO 3: classe Calculator com métodos ESTÁTICOS.
 *
 * Não precisa criar objeto: chama direto pelo nome da classe,
 * do mesmo jeito que fazemos com Math.sqrt(...).
 *
 *   Calculator.circumference(radius)
 *   Calculator.volume(radius)
 *   Calculator.PI
 *
 * Exemplo de entrada:  3.0
 */
public class Ex11EstaticoVersao3 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        double c = Calculator.circumference(radius);
        double v = Calculator.volume(radius);

        System.out.printf("Circumference: %.2f%n", c);
        System.out.printf("Volume: %.2f%n", v);
        System.out.printf("PI value: %.2f%n", Calculator.PI);

        // Calculator calc = new Calculator();   // ERRO: o construtor é privado

        sc.close();
    }
}
