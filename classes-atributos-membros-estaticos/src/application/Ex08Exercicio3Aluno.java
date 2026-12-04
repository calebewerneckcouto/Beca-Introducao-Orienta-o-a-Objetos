package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Student;

/**
 * Exercício 3: ler o nome de um aluno e suas três notas
 * (1º trimestre vale 30, 2º e 3º valem 35 cada).
 * Mostrar a nota final, se foi aprovado (PASS) ou não (FAILED)
 * e, se não, quantos pontos faltam para o mínimo (60).
 *
 * Exemplos de entrada:
 *   Alex Green  27.00 31.00 32.00  -> FINAL GRADE = 90.00, PASS
 *   Alex Green  17.00 20.00 15.00  -> FINAL GRADE = 52.00, FAILED, MISSING 8.00 POINTS
 */
public class Ex08Exercicio3Aluno {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Student student = new Student();

        System.out.println("Enter student name and the three grades:");
        student.name = sc.nextLine();
        student.grade1 = sc.nextDouble();
        student.grade2 = sc.nextDouble();
        student.grade3 = sc.nextDouble();

        System.out.printf("FINAL GRADE = %.2f%n", student.finalGrade());

        if (student.isApproved()) {
            System.out.println("PASS");
        }
        else {
            System.out.println("FAILED");
            System.out.printf("MISSING %.2f POINTS%n", student.missingPoints());
        }

        sc.close();
    }
}
