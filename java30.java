import java.util.*;

public class java30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        while (true) {
            if (num % 400 == 0 || (num % 4 == 0 && num % 100 != 0)) {
                System.out.println(num);
                break;
            }
            num++;
        }
    }
}