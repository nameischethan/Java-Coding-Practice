import java.io.*;
import java.util.*;

public class java13 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int copies = sc.nextInt();
        int copysold = sc.nextInt();
        int costprint = sc.nextInt();
        
        int totalrevenue = (int)  copies * copysold;
        int totalcost = (int) (copies*costprint)+100 ;
        int profit = (int) totalrevenue-totalcost;
         System.out.print(profit);
               
    }
}