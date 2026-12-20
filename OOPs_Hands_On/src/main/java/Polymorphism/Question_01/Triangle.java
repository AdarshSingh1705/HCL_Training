package Polymorphism.Question_01;

public class Triangle extends Shape{

    @Override
    public void draw(){
        System.out.println("Drawing Trianlge!");
    }

    @Override
    public void erase(){
        System.out.println("Erasing Triangle!");
    }

}
