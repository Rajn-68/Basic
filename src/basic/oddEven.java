package basic;

import java.util.Scanner;

public class oddEven {
    public static void main(String[] args) {
        Scanner raj =new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int n = raj.nextInt();
        if(n%2==0)
        System.out.println("Even Number");
        else
        System.out.println("Odd Number");

    }
}
