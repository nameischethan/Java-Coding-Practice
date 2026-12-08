import java.io.*;
import java.util.*;

public class java23{

    public static void main(String[] args) {
       Scanner sc = new Scanner (System.in);
       
       int price1 = sc.nextInt();
       int hr1 = sc.nextInt();
       int price2 = sc.nextInt();
       int time = sc.nextInt();
       
       float hr = (float) time/60;
        int timehr = (int) Math.ceil(hr);
        
        int hr2 = (int) timehr-hr1;
        
        int amount1 = (int) price1 * hr1;
        int amount2 = (int) hr2*price2;
        
        System.out.print(amount1 + amount2);
       
       
    }
}