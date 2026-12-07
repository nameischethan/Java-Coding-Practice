import java.io.*;
import java.util.*;

public class java20 {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       char input = sc.next().charAt(0);
       
       if (input == 'a' || input == 'e' || input == 'i' || input =='o' || input =='u'|| input == 'A' || input == 'E' || input == 'I' || input =='O' || input =='U') {
        System.out.println("Vowel");
       }
        else if (Character.isLetter(input)) {
            System.out.println("Consonant");
        }
       else {
        System.out.println("Not an alphabet");
       }
       
    }
}