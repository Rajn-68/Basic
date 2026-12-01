package basic;

import java.util.Scanner;

public class simpleIntrest {
    public static void main(String[] args) {
        Scanner raj = new Scanner(System.in);
        System.out.print("Total Number:  ");
        int a = raj.nextInt();
        System.out.print("Discount of percentage: ");
        int b = raj.nextInt();
        int result =((a*b)/100);
        System.out.println(result);
    }
}
