package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Product;

/**
 * Segundo problema exemplo: produto em estoque.
 *
 * Ler nome, preço e quantidade de um produto. Depois:
 *   - mostrar os dados do produto (com valor total no estoque);
 *   - realizar uma entrada no estoque e mostrar de novo;
 *   - realizar uma saída no estoque e mostrar de novo.
 *
 * Exemplo de entrada:  TV  900.00  10  5  3
 * Saída final:  Updated data: TV, $ 900.00, 12 units, Total: $ 10800.00
 */
public class Ex04ProdutoEstoque {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Product product = new Product();
        System.out.println("Enter product data: ");
        System.out.print("Name: ");
        product.name = sc.nextLine();
        System.out.print("Price: ");
        product.price = sc.nextDouble();
        System.out.print("Quantity in stock: ");
        product.quantity = sc.nextInt();

        System.out.println();
        // Concatenar um objeto com String chama o toString() automaticamente
        System.out.println("Product data: " + product);

        System.out.println();
        System.out.print("Enter the number of products to be added in stock: ");
        int quantity = sc.nextInt();
        product.addProducts(quantity);

        System.out.println();
        System.out.println("Updated data: " + product);

        System.out.println();
        System.out.print("Enter the number of products to be removed from stock: ");
        quantity = sc.nextInt();
        product.removeProducts(quantity);

        System.out.println();
        System.out.println("Updated data: " + product);

        sc.close();
    }
}
