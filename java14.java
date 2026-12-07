import java.io.*;
import java.util.*;

public class java14 {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int input = sc.nextInt();
       int firstnum = (int) input/1000;
       int secondnum = (int) input%10 ;
       
       int result = (int) firstnum + secondnum;
       
       System.out.println(result);
       
    }
}