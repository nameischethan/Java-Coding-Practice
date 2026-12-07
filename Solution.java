import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int Dollar1 = sc.nextInt();
       int cent1 = sc.nextInt();
       int Dollar2 = sc.nextInt();
       int cent2 = sc.nextInt();
       
       int Dollar = (int) Dollar1 + Dollar2;
       int cent = (int) cent1 + cent2;
       
       if (cent >= 100){
          System.out.println(Dollar+1);
          System.out.println(cent-100);
       }
      
       else {
        System.out.println(Dollar);
          System.out.println(cent);
       }
       
       
       
      
       
    }
}