import java.io.*;
import java.util.*;

public class java16 {

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int friends = sc.nextInt();
      int teams = sc.nextInt();
      
      int numteams = (int) friends/teams;
      int leftout = (int) friends%teams;
      
      System.out.print("The number of friends in each team is " + numteams);
      System.out.print(" and left out is " + leftout);
    }
}