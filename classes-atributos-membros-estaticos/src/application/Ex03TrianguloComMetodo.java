package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Triangle;

/**
 * Criando um MÉTODO para obter os benefícios de reaproveitamento e delegação.
 *
 * O cálculo da área agora está dentro da classe Triangle (método area()).
 * O programa principal só pede: x.area() e y.area().
 *
 *   x.area()  ->  6.0
 *   y.area()  ->  7.5638
 *
 * Exemplo de entrada:  3.00 4.00 5.00  7.50 4.50 4.02
 */
public class Ex03TrianguloComMetodo {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Triangle x, y;
        x = new Triangle();
        y = new Triangle();

        System.out.println("Enter the measures of triangle X: ");
        x.a = sc.nextDouble();
        x.b = sc.nextDouble();
        x.c = sc.nextDouble();
        System.out.println("Enter the measures of triangle Y: ");
        y.a = sc.nextDouble();
        y.b = sc.nextDouble();
        y.c = sc.nextDouble();

        double areaX = x.area();
        double areaY = y.area();

        System.out.printf("Triangle X area: %.4f%n", areaX);
        System.out.printf("Triangle Y area: %.4f%n", areaY);

        if (areaX > areaY) {
            System.out.println("Larger area: X");
        }
        else {
            System.out.println("Larger area: Y");
        }

        sc.close();
    }
}
