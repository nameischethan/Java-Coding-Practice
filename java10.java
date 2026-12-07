import java.io.*;
import java.util.*;

public class java10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float number1 = sc.nextFloat();
        float number2 = sc.nextFloat();
        double squareroot = Math.sqrt(number1);
        double power = Math.pow(number1 , number2);
        System.out.println("Square Root of first number: " + squareroot );
        System.out.println("First number raised to the power of second number: "+ power);
        System.out.println("Absolute value of first number: " + number1);
        System.out.println("Absolute value of second number: " + number2);
    }
}