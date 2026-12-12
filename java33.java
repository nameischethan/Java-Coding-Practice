import java.util.*;

public class java33 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int act = 4;

        System.out.print(act + " ");

        for (int i = 1; i < num; i++) {
            act = act + (i * i);
            System.out.print(act + " ");
        }
    }
}