import java.io.*;
import java.util.*;

public class java09 {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double number = sc.nextDouble();
    int number1 = (int) number;
    int number2 =  (int) Math.ceil(number);
    int number3 = (int) Math.floor(number);
    
    System.out.println(number1);
    System.out.println(number2);
    System.out.println(number3);
    }
}