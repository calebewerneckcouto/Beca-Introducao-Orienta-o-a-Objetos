package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Employee;

/**
 * Exercício 2: ler nome, salário bruto e imposto de um funcionário.
 * Mostrar nome e salário líquido. Depois aumentar o salário bruto
 * por uma porcentagem e mostrar de novo.
 *
 * Exemplo de entrada:  Joao Silva  6000.00  1000.00  10.0
 * Saída:  Employee: Joao Silva, $ 5000.00 | Updated data: Joao Silva, $ 5600.00
 */
public class Ex07Exercicio2Funcionario {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Employee emp = new Employee();

        System.out.print("Name: ");
        emp.name = sc.nextLine();
        System.out.print("Gross salary: ");
        emp.grossSalary = sc.nextDouble();
        System.out.print("Tax: ");
        emp.tax = sc.nextDouble();

        System.out.println();
        System.out.println("Employee: " + emp);

        System.out.println();
        System.out.print("Which percentage to increase salary? ");
        double percentage = sc.nextDouble();
        emp.increaseSalary(percentage);

        System.out.println();
        System.out.println("Updated data: " + emp);

        sc.close();
    }
}
