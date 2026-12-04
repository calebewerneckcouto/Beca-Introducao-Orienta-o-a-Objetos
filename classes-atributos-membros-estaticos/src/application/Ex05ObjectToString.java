package application;

import java.util.Locale;

import entities.Product;
import entities.Triangle;

/**
 * Object e toString.
 *
 * Toda classe em Java é uma subclasse da classe Object.
 * Object possui os seguintes métodos:
 *   - getClass()  -> retorna o tipo do objeto
 *   - equals()    -> compara se o objeto é igual a outro
 *   - hashCode()  -> retorna um código hash do objeto
 *   - toString()  -> converte o objeto para String
 */
public class Ex05ObjectToString {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        Triangle t = new Triangle();
        t.a = 3.0;
        t.b = 4.0;
        t.c = 5.0;

        Product p = new Product();
        p.name = "TV";
        p.price = 900.0;
        p.quantity = 10;

        // Triangle NÃO sobrescreve toString: aparece o padrão de Object
        // (nome da classe + @ + código hash), que não ajuda muito.
        System.out.println("Triangle (toString padrão): " + t);

        // Product SOBRESCREVE toString: aparece o texto que nós definimos.
        System.out.println("Product (toString próprio): " + p);

        System.out.println();
        System.out.println("getClass(): " + t.getClass().getName());
        System.out.println("hashCode(): " + t.hashCode());

        // equals padrão compara REFERÊNCIAS (se é o mesmo objeto na memória)
        Triangle t2 = new Triangle();
        t2.a = 3.0;
        t2.b = 4.0;
        t2.c = 5.0;
        Triangle t3 = t;   // t3 aponta para o MESMO objeto que t

        System.out.println();
        System.out.println("t.equals(t2): " + t.equals(t2) + "  (objetos diferentes, mesmo com valores iguais)");
        System.out.println("t.equals(t3): " + t.equals(t3) + "  (mesmo objeto)");
    }
}
