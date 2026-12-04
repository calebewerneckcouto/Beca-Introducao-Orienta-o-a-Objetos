package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Rectangle;

/**
 * Exercício 1: ler largura e altura de um retângulo e mostrar
 * área, perímetro e diagonal, usando a classe Rectangle.
 *
 * Exemplo de entrada:  3.00 4.00
 * Saída:  AREA = 12.00 | PERIMETER = 14.00 | DIAGONAL = 5.00
 */
public class Ex06Exercicio1Retangulo {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Rectangle rect = new Rectangle();

        System.out.println("Enter rectangle width and height:");
        rect.width = sc.nextDouble();
        rect.height = sc.nextDouble();

        System.out.printf("AREA = %.2f%n", rect.area());
        System.out.printf("PERIMETER = %.2f%n", rect.perimeter());
        System.out.printf("DIAGONAL = %.2f%n", rect.diagonal());

        sc.close();
    }
}
