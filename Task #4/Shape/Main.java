import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void drawAllShapes(List<? extends Shape> shapes) {
        System.out.println("Drawing " + shapes.size() + " shape(s):");
        for (Shape shape : shapes) {
            shape.draw();
        }
        System.out.println("------------------------");
    }
    public static void main(String[] args) {
        System.out.println("=== Shapes Testing ===");

        System.out.println("1. Creating ArrayList<Rectangle>:");
        List<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle(5, 10));
        rectangles.add(new Rectangle(3, 7));
        System.out.println("   Added 2 rectangles");

        System.out.println("2. Creating ArrayList<Circle>:");
        List<Circle> circles = new ArrayList<>();
        circles.add(new Circle(5));
        circles.add(new Circle(3.5));
        circles.add(new Circle(7));
        System.out.println("   Added 3 circles\n");

        System.out.println("3. Passing Rectangle list to drawAllShapes():");
        drawAllShapes(rectangles);

        System.out.println("4. Passing Circle list to drawAllShapes():");
        drawAllShapes(circles);

        System.out.println("5. Testing with mixed Shape list:");
        List<Shape> mixedShapes = new ArrayList<>();
        mixedShapes.add(new Rectangle(8, 12));
        mixedShapes.add(new Circle(4));
        mixedShapes.add(new Rectangle(2, 3));
        System.out.println("   Created mixed list with 2 rectangles and 1 circle");
        drawAllShapes(mixedShapes);

    }
}
