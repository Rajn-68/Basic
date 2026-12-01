package basic;

import java.util.Scanner;

public class bodmas {
    public static void main(String[] args) {
        Scanner raj = new Scanner(System.in);

        int a = raj.nextInt();
        int b = raj.nextInt();
        int c = raj.nextInt();
        int d = raj.nextInt();

        int y = (a*b-c+d);
        System.out.println(y);
    }
}
