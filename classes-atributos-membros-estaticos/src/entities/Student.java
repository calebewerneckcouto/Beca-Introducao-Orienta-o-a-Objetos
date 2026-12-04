package entities;

/**
 * Exercício 3.
 *
 * Nota 1 vale 30 pontos, notas 2 e 3 valem 35 cada (total 100).
 * Para ser aprovado, o aluno precisa de no mínimo 60 pontos.
 */
public class Student {

    public String name;
    public double grade1;
    public double grade2;
    public double grade3;

    public double finalGrade() {
        return grade1 + grade2 + grade3;
    }

    public boolean isApproved() {
        return finalGrade() >= 60.0;
    }

    public double missingPoints() {
        if (finalGrade() < 60.0) {
            return 60.0 - finalGrade();
        }
        return 0.0;
    }
}
