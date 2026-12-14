package Qn_04;

public class Eagle extends Animal implements Flyable {

    @Override
    public void fly() {
        System.out.println("Eagle is flying.");
    }
}