import java.io.*;
import java.util.*;

public class java11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int minutes = sc.nextInt();
        int seconds = (int) minutes * 60;
        System.out.println(seconds);
    }
}