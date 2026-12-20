package Polymorphism.Question_01;

public class Exe_Main {
    public static void main(String[] args) {

        Shape c = new Circle();
        Shape s = new Square();
        Shape t = new Triangle();

        c.draw();
        c.erase();

        s.draw();
        s.erase();

        t.draw();
        t.erase();

    }
}
