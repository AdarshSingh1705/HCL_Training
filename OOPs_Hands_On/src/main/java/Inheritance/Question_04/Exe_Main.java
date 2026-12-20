package Inheritance.Question_04;

// Create a base class called Fruit with the attributes name, taste, and size.
// Add an eat() method that describes the fruit’s name and taste.
// Then create Apple and Orange classes that inherit from Fruit and
// override the eat() method to describe the taste of each fruit.

public class Exe_Main {
    public static void main(String[] args) {

        Fruit apple = new Apple("MEDIUM");
        Fruit orange = new Orange("LARGE");

        apple.eat();
        orange.eat();

    }
}
