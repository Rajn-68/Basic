package basic;

import java.util.Scanner;

public class squareOfNumber {
    public static void main(String[] args) {
        Scanner raj = new Scanner(System.in);
        System.out.print("Enter the number: ");
        double a = raj.nextDouble();
        System.out.print("Square of thr number: ");
        double square = a*a;
        System.out.println(square);
    }
}
