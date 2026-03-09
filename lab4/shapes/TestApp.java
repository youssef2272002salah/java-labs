package shapes;

import java.util.ArrayList;

// abstract base class
abstract class Shape {
    public abstract void draw();
}

// Rectangle class
class Rectangle extends Shape {

    @Override
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}

// Circle class
class Circle extends Shape {

    @Override
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

// Test class 
public class TestApp {

    // Generic method that accepts Shape and its children
    // if we use ArrayList<Shape> it will accept only Shape and not its children
    public static void drawShapes(ArrayList<? extends Shape> shapeList) {

        for (Shape s : shapeList) {
            s.draw();
        }
    }

    public static void main(String[] args) {

        // ArrayList of Rectangle
        ArrayList<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle());
        rectangles.add(new Rectangle());

        // ArrayList of Shape
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Rectangle());
        shapes.add(new Circle());

        System.out.println("Rectangles:");
        drawShapes(rectangles);

        System.out.println("\nShapes:");
        drawShapes(shapes);
    }
}
