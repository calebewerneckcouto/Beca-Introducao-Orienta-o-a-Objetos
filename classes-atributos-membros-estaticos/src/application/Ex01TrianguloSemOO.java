package application;

import java.util.Locale;
import java.util.Scanner;

/**
 * Resolvendo um problema SEM orientação a objetos.
 *
 * Ler as medidas dos lados de dois triângulos X e Y, mostrar as áreas
 * e dizer qual tem a maior área. Fórmula de Heron:
 *
 *   p = (a + b + c) / 2
 *   area = raiz( p (p - a) (p - b) (p - c) )
 *
 * Problema: usamos 6 variáveis soltas (aX, bX, cX, aY, bY, cY)
 * e o cálculo da área está repetido. Veja a melhoria em Ex02 e Ex03.
 *
 * Exemplo de entrada:  3.00 4.00 5.00  7.50 4.50 4.02
 * Saída:  Triangle X area: 6.0000 | Triangle Y area: 7.5638 | Larger area: Y
 */
public class Ex01TrianguloSemOO {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double xA, xB, xC, yA, yB, yC;

        System.out.println("Enter the measures of triangle X: ");
        xA = sc.nextDouble();
        xB = sc.nextDouble();
        xC = sc.nextDouble();
        System.out.println("Enter the measures of triangle Y: ");
        yA = sc.nextDouble();
        yB = sc.nextDouble();
        yC = sc.nextDouble();

        double p = (xA + xB + xC) / 2.0;
        double areaX = Math.sqrt(p * (p - xA) * (p - xB) * (p - xC));

        p = (yA + yB + yC) / 2.0;
        double areaY = Math.sqrt(p * (p - yA) * (p - yB) * (p - yC));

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
