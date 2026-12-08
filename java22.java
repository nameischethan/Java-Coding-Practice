
import java.util.*;

public class java22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int num1 = (num / 10) % 10;

        if (num >= 100 && num <= 999) {
            if (num1 % 3 == 0) {
                System.out.println("Trendy Number");
            }
            else {
                System.out.println("Not a Trendy Number");
            }
        }
        else {
            System.out.println("Invalid Number");
        }
    }
}
