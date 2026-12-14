package Qn_07;

public class Rectangle extends Shape {

    double length = 10;
    double width = 5;

    @Override
    void area() {
        double result = length * width;
        System.out.println("Area of Rectangle: " + result);
    }
}