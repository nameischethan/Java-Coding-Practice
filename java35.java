
import java.util.*;

public class java35 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int sum = 6;

        System.out.print(sum + " ");

        for (int i = 1; i < n; i++) {
            sum = sum + (6 - 1) * i;

            System.out.print(sum + " ");
        }

        sc.close();
    }
}


