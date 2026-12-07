import java.io.*;
import java.util.*;

public class java18 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        
        double Interest = (double) (amount*B*C)/100;
        double TotalAmount = (double) amount+Interest;
        double Discount = (double) 0.02*Interest;
        double FinalSettlement = (double) TotalAmount-Discount;
        
        System.out.printf("Interest: " + "%.2f%n", Interest);
         System.out.printf("Total Amount: "+ "%.2f%n", TotalAmount);
         System.out.printf("Discount: "+ "%.2f%n",Discount);
         System.out.printf("Final Settlement Amount: " + "%.2f%n",FinalSettlement);
    }
}