# Classes, Atributos, Métodos e Membros Estáticos em Java

Exemplos do capítulo **Classes, atributos, métodos, membros estáticos** do curso *Programação Orientada a Objetos com Java* (Prof. Dr. Nelio Alves – educandoweb.com.br).

Cada classe do pacote `application` tem seu próprio método `main` e pode ser executada separadamente.

## Estrutura do projeto

```
src/
├── application/   -> programas principais (com main)
├── entities/      -> classes que representam entidades (Triangle, Product, ...)
└── util/          -> classes utilitárias (Calculator, CurrencyConverter)
```

## Conteúdo

### Programas (`application`)

| Arquivo | Tema |
|---|---|
| `Ex01TrianguloSemOO` | Problema dos triângulos resolvido **sem** orientação a objetos |
| `Ex02TrianguloComClasse` | Mesmo problema usando a classe `Triangle` com três atributos |
| `Ex03TrianguloComMetodo` | Mesmo problema usando o método `area()` da classe |
| `Ex04ProdutoEstoque` | Produto em estoque: entrada e saída de produtos |
| `Ex05ObjectToString` | Classe `Object`: `toString`, `getClass`, `hashCode` e `equals` |
| `Ex06Exercicio1Retangulo` | Exercício 1: área, perímetro e diagonal de um retângulo |
| `Ex07Exercicio2Funcionario` | Exercício 2: salário líquido e aumento de salário |
| `Ex08Exercicio3Aluno` | Exercício 3: nota final, aprovado/reprovado e pontos que faltam |
| `Ex09EstaticoVersao1` | Membros estáticos – versão 1: métodos na própria classe do programa |
| `Ex10EstaticoVersao2` | Membros estáticos – versão 2: calculadora com membros de instância |
| `Ex11EstaticoVersao3` | Membros estáticos – versão 3: calculadora com métodos estáticos |
| `Ex12ConversorMoeda` | Exercício de fixação: conversão de dólar para real com IOF |

### Classes de apoio

| Arquivo | Descrição |
|---|---|
| `entities/Triangle` | Atributos `a`, `b`, `c` e método `area()` (fórmula de Heron) |
| `entities/Product` | Produto com `totalValueInStock()`, `addProducts()`, `removeProducts()` e `toString()` |
| `entities/Rectangle` | Retângulo com `area()`, `perimeter()` e `diagonal()` |
| `entities/Employee` | Funcionário com `netSalary()` e `increaseSalary()` |
| `entities/Student` | Aluno com `finalGrade()`, `isApproved()` e `missingPoints()` |
| `util/CalculatorInstancia` | Calculadora com membros de instância (versão 2) |
| `util/Calculator` | Calculadora com membros estáticos (versão 3) |
| `util/CurrencyConverter` | Conversor de moeda com método estático |

## Resumo da teoria

### Classe

É um tipo estruturado que pode conter **membros**:
- **Atributos** (dados / campos)
- **Métodos** (funções / operações)

Também pode prover construtores, sobrecarga, encapsulamento, herança e polimorfismo.

Exemplos: entidades (`Produto`, `Cliente`, `Triangulo`), serviços (`ProdutoService`), controladores (`ProdutoController`), utilitários (`Calculadora`).

### Classe x Objeto

- **Classe**: é a definição do tipo.
- **Objeto**: é uma instância da classe.

```java
Triangle x, y;          // variáveis na memória Stack (guardam endereços)
x = new Triangle();     // objeto criado na memória Heap
y = new Triangle();
```

### Anatomia de uma classe

```java
package entities;                     // pacote da classe

public class Triangle {               // nome da classe

    public double a;                  // atributos
    public double b;
    public double c;

    public double area() {            // tipo de retorno, nome e parâmetros
        double p = (a + b + c) / 2.0; // corpo do método
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}
```

### Por que usar métodos?

1. **Reaproveitamento de código**: elimina código repetido no programa principal.
2. **Delegação de responsabilidades**: quem sabe calcular a área do triângulo é o próprio triângulo.

### Object e toString

Toda classe em Java é subclasse de `Object`, que possui:

| Método | O que faz |
|---|---|
| `getClass()` | Retorna o tipo do objeto |
| `equals()` | Compara se o objeto é igual a outro |
| `hashCode()` | Retorna um código hash do objeto |
| `toString()` | Converte o objeto para String |

```java
@Override
public String toString() {
    return name + ", $ " + String.format("%.2f", price);
}
```

### Membros estáticos

- Também chamados **membros de classe** (em oposição a membros de instância).
- Fazem sentido independentemente de objetos: são chamados pelo **nome da classe**.
- Aplicações comuns: classes utilitárias (`Math.sqrt`) e constantes.
- Dentro de um método estático **não** é possível chamar membros de instância da mesma classe.

```java
public class Calculator {
    public static final double PI = 3.14159;

    public static double circumference(double radius) {
        return 2.0 * PI * radius;
    }
}

double c = Calculator.circumference(3.0);   // sem new
```

| | Membro de instância | Membro estático |
|---|---|---|
| Exemplo | `x.area()` | `Calculator.volume(3.0)` |
| Precisa de objeto? | Sim | Não |
| Quando usar | O resultado depende do objeto | O resultado não depende do objeto |

## Como executar

1. Abra a pasta do projeto no IntelliJ IDEA (**File → Open**).
2. Se pedir, configure o JDK (versão 17 ou mais recente).
3. Abra uma classe em `src/application` e clique no ▶ ao lado do `main`.
4. Nos programas que leem dados do teclado, digite no painel **Run**. O comentário no topo de cada classe traz um exemplo de entrada e a saída esperada.
