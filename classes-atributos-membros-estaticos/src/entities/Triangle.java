package entities;   // pacote da classe

/**
 * Classe: é a definição do tipo.
 * Objetos: são instâncias da classe (criados com new).
 *
 * UML:
 *   +------------------+
 *   |     Triangle     |
 *   +------------------+
 *   | - a : double     |   <- atributos
 *   | - b : double     |
 *   | - c : double     |
 *   +------------------+
 *   | + area() : double|   <- métodos
 *   +------------------+
 */
public class Triangle {        // nome da classe

    // Atributos da classe.
    // "public" indica que o atributo pode ser usado em outros arquivos.
    public double a;
    public double b;
    public double c;

    // Método: tipo de retorno (double), nome (area) e lista de parâmetros (vazia).
    // Benefícios:
    //   1) Reaproveitamento: o cálculo não se repete no programa principal.
    //   2) Delegação: quem sabe calcular a área do triângulo é o próprio triângulo.
    public double area() {
        double p = (a + b + c) / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));   // fórmula de Heron
    }
}
