package entities;

/**
 * UML:
 *   +--------------------------------------+
 *   |               Product                |
 *   +--------------------------------------+
 *   | - name : String                      |
 *   | - price : double                     |
 *   | - quantity : int                     |
 *   +--------------------------------------+
 *   | + totalValueInStock() : double       |
 *   | + addProducts(quantity : int) : void |
 *   | + removeProducts(quantity: int): void|
 *   +--------------------------------------+
 */
public class Product {

    public String name;
    public double price;
    public int quantity;

    public double totalValueInStock() {
        return price * quantity;
    }

    // "this.quantity" é o ATRIBUTO do objeto;
    // "quantity" sozinho é o PARÂMETRO recebido pelo método.
    public void addProducts(int quantity) {
        this.quantity += quantity;
    }

    public void removeProducts(int quantity) {
        this.quantity -= quantity;
    }

    // Sobrescreve o toString herdado de Object:
    // define como o objeto vira texto (ex.: "Product data: " + product)
    @Override
    public String toString() {
        return name
                + ", $ "
                + String.format("%.2f", price)
                + ", "
                + quantity
                + " units, Total: $ "
                + String.format("%.2f", totalValueInStock());
    }
}
