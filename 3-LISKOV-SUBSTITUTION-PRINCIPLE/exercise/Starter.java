// LSP Practice Exercise — starter code. Square silently breaks Rectangle's
// contract. Redesign so substituting Square for Rectangle can never surprise
// a caller. See README.md in this folder for the full task and requirements.

interface Shape {
    double getArea();
}

class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }

    @Override 
    public double getArea(){
        return width * height;
    }
}

class Square implements Shape {
    private double side;

    public Square(double side){
        this.side = side;
    }

    @Override 
    public double getArea(){
        return side * side;
    }
}

class PrintService {
    public void printArea(Shape shape){
        System.out.println("The shape area is = " + shape.getArea());
    }
}


public class Starter {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(5, 10);
        Shape square = new Square(5);
        PrintService print = new PrintService();

        print.printArea(rectangle);
        print.printArea(square);
    }
}

// Chose Option A over Option B because it removes the "is-a" relationship
// entirely rather than papering over it with immutability. A Square is not
// a Rectangle in the LSP sense — Rectangle promises independent width/height
// control, which Square can't honor. Option B (immutable Square extends
// Rectangle) still leaves a misleading type hierarchy: a caller holding a
// Rectangle reference can't tell that width/height are coupled. Option A
// makes the incorrect assumption unrepresentable at the type level, and each
// class exposes only the constructor parameters it actually needs.