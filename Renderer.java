
class Shape {

    void draw() {
        System.out.println("Shape");
    }
}

class Circle extends Shape {

    @Override
    void draw() {
        System.out.println("Circle");
    }
}

class Square extends Shape {

    @Override
    void draw() {
        System.out.println("Square");
    }
}

class Renderer {

    // Method overloading
    void draw(Shape s) {
        System.out.println("Draw Shape");
    }

    void draw(Circle c) {
        System.out.println("Draw Circle");
    }

    void draw(Square s) {
        System.out.println("Draw Square");
    }

    public static void main(String[] args) {

        Renderer r = new Renderer();

        Shape s1 = new Circle();
        Shape s2 = new Square();

        System.out.println("Overloading:");

        r.draw(s1);
        r.draw(s2);

        System.out.println("Overriding:");

        s1.draw();
        s2.draw();
    }
}
