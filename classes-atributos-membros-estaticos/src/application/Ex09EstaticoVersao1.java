package application;

import java.util.Locale;
import java.util.Scanner;

/**
 * Membros estáticos — VERSÃO 1: métodos na própria classe do programa.
 *
 * Problema: ler um raio e mostrar a circunferência, o volume de uma esfera
 * com esse raio e o valor de PI com duas casas decimais.
 *
 * Nota: dentro de um método estático (como o main) você NÃO pode chamar
 * membros de instância da mesma classe. Por isso circumference, volume
 * e PI precisam ser static aqui.
 *
 * Exemplo de entrada:  3.0
 * Saída:  Circumference: 18.85 | Volume: 113.10 | PI value: 3.14
 */
public class Ex09EstaticoVersao1 {

    public static final double PI = 3.14159;

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        double c = circumference(radius);
        double v = volume(radius);

        System.out.printf("Circumference: %.2f%n", c);
        System.out.printf("Volume: %.2f%n", v);
        System.out.printf("PI value: %.2f%n", PI);

        sc.close();
    }

    public static double circumference(double radius) {
        return 2.0 * PI * radius;
    }

    public static double volume(double radius) {
        return 4.0 * PI * radius * radius * radius / 3.0;
    }
}
