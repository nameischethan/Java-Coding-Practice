import java.io.*;
import java.util.*;

public class java27 {

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int age = sc.nextInt();
      double time = sc.nextDouble();
      
      if (age>13){
        if(time == 10.15 ||  time == 18.00 || time==22.00){
            System.out.println("$5.00" );
        }
            else if(time==13.30){
                System.out.println("$2.00" );
               
        }
      }
      else{
        
            System.out.println("$2.00" );
        }
      }
      
      
    }
