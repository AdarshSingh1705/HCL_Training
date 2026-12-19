package Inheritance.Question_01;

//Create a class Animal with methods eat() and sleep()
//Create a child class Bird that extends Animal and overrides eat() and sleep() methods.
// Add a new method fly()
//Create an object of Animal and call eat() and sleep()
// Create an object of Bird and call eat(), sleep(), and fly()


public class Main {

    public static void main(String[] args){

        Animal animal = new Animal();
        Bird bird = new Bird();

        animal.eat();
        animal.sleep();

        bird.eat();
        bird.sleep();
        bird.fly();

    }

}
