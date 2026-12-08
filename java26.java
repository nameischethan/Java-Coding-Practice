
import java.util.*;

public class java26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int investment = sc.nextInt();
        int returns = sc.nextInt();

        if (investment < 0 || returns < 0) {
            System.out.println("Invalid Input");
        }
        else if (investment == returns) {
            System.out.println("No Profit, No Loss");
        }
        else {
            int profit = Math.abs(returns - investment);

            int percentage = (int) ((double) profit / investment * 100);

            if (returns > investment) {
                System.out.println("Profit - " + percentage + "%");
            }
            else {
                System.out.println("Loss - " + percentage + "%");
            }
        }
    }
}
