package Inheritance.Question_01;

public class Bird extends Animal{

    @Override
    public void eat(){
        System.out.println("Bird eats!");
    }

    @Override
    public void sleep(){
        System.out.println("Bird Sleeps!");
    }

    public void fly(){
        System.out.println("Bird's can fly");
    }

}
