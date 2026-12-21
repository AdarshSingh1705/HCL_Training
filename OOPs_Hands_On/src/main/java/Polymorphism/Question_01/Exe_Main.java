package Polymorphism.Question_01;

/*
Create a class Shape with two methods:
- draw(), which prints "Drawing Shape"
- erase(), which prints "Erasing Shape"

Create subclasses Circle, Triangle, and Square.
Override both draw() and erase() in each subclass.

Expected outputs:
- draw(): "Drawing Circle", "Drawing Triangle", "Drawing Square"
- erase(): "Erasing Circle", "Erasing Triangle", "Erasing Square"

Create objects using polymorphism:
Shape c = new Circle();
Shape t = new Triangle();
Shape s = new Square();

Call draw() and erase() on each object to observe polymorphism.
*/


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
