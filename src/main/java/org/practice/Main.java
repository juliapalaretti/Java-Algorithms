package org.practice;
import org.practice.GravityCalculator.Gravity;

public class Main {
    public static void main(String[] args) {
        Gravity gravity = new Gravity(10d, 0d, 0d);
        double finalPosition = gravity.computeFinalPosition();

        System.out.println("The final position of the object after " + gravity.getTime()
                + "s is " + finalPosition + "m.");
    }
}