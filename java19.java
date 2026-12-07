import java.io.*;
import java.util.*;

public class java19 {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int year = sc.nextInt();
       
       int check = year%4;
       int verify = year%100;
       
      if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
    System.out.println("Schedule Event");
}
else {
    System.out.println("No Event This Year");
}
    }
}