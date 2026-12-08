import java.io.*;
import java.util.*;

public class java28 {

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int num = sc.nextInt();
      
      int result = (int) (num*(num+1)*((2*num)+1)/6) ;
      
      System.out.print(result);
     }
}