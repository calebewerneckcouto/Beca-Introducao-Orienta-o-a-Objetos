package entities;

/**
 * Exercício 2.
 *
 *   +-------------------------------------------+
 *   |                 Employee                  |
 *   +-------------------------------------------+
 *   | - name : String                           |
 *   | - grossSalary : double                    |
 *   | - tax : double                            |
 *   +-------------------------------------------+
 *   | + netSalary() : double                    |
 *   | + increaseSalary(percentage: double): void|
 *   +-------------------------------------------+
 */
public class Employee {

    public String name;
    public double grossSalary;
    public double tax;

    // salário líquido = bruto - imposto
    public double netSalary() {
        return grossSalary - tax;
    }

    // somente o salário bruto é afetado pela porcentagem
    public void increaseSalary(double percentage) {
        grossSalary += grossSalary * percentage / 100.0;
    }

    @Override
    public String toString() {
        return name + ", $ " + String.format("%.2f", netSalary());
    }
}
