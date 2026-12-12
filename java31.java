import java.io.*;
import java.util.*;

public class java31 {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int num = sc.nextInt();
       
       if (num<=1){
        System.out.println("Regular Product");
       }
       else{
        boolean prime = true;
         for (int i = 2; i <= Math.sqrt(num); i++) {
        if (num % i == 0) {
            prime = false;
            break;
        }
    }

    if (prime) {
        System.out.println("Premium Product");
    }
    else {
        System.out.println("Regular Product");
    }
}
       }
    }
