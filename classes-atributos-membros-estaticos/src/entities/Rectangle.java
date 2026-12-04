package entities;

/**
 * Exercício 1.
 *
 *   +-----------------------+
 *   |       Rectangle       |
 *   +-----------------------+
 *   | - width : double      |
 *   | - height : double     |
 *   +-----------------------+
 *   | + area() : double     |
 *   | + perimeter() : double|
 *   | + diagonal() : double |
 *   +-----------------------+
 */
public class Rectangle {

    public double width;
    public double height;

    public double area() {
        return width * height;
    }

    public double perimeter() {
        return 2 * (width + height);
    }

    public double diagonal() {
        return Math.sqrt(width * width + height * height);
    }
}
