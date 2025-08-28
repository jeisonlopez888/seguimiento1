package co.edu.uniquindio;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Rectangle(3, 4),
                new Circle(5),
                new Triangle(6, 2)
        };

        AreaCalculator calculator = new AreaCalculator();

        // Mostrar el área de cada figura
        for (Shape shape : shapes) {
            System.out.println(shape.getClass().getSimpleName() + " área: " + shape.getArea());
        }

        // Mostrar el área total
        double totalArea = calculator.sum(shapes);
        System.out.println("Área total: " + totalArea);
    }
}
