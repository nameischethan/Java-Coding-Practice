import java.io.*;
import java.util.*;

public class java12 {

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int X = sc.nextInt();
      int Y = sc.nextInt();
      int result1 = (X*Y);
      int result2 = ((X*Y)%12) ;
      
      
      if (X*Y <= 12) {
        System.out.println(result1);
          }
          else if ( result2 == 0)
            {
                System.out.println(12);
            }
              else {
                 System.out.println(result2);
              }
               
          
    }
}