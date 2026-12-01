package basic;

import java.util.Scanner;

public class arthimeticOperator {
    public static void main(String[] args) {
        Scanner raj =new Scanner(System.in);
        System.out.println("For Adding");
        System.out.print("give First Number: ");
        double a = raj.nextDouble();
        System.out.print("give second Number: ");
        double b = raj.nextDouble();
        System.out.print("Total: ");
        double value = (a+b);
        System.out.println(value);


        System.out.println("For subtraction");
        System.out.print("give First Number: ");
        double ab = raj.nextDouble();
        System.out.print("give second Number: ");
        double bc = raj.nextDouble();
        System.out.print("subtract result:  ");
        double result = (ab-bc);
        System.out.println(result);

        System.out.println("for multiplication");
        System.out.print("give First Number: ");
        double x = raj.nextDouble();
        System.out.print("give second Number: ");
        double y = raj.nextDouble();
        System.out.print("Multiplication: ");
        double multiply = (x*y);
        System.out.println(multiply);


        System.out.println("For divide");
        System.out.print("give First Number: ");
        double d1 = raj.nextDouble();
        System.out.print("give Second Number: ");
        double d2 = raj.nextDouble();
        System.out.print("Divide value: ");
        double divide = (d1/d2);
        System.out.println(divide);


        System.out.println("For Modules");
        System.out.print("give First Number: ");
        double m1 = raj.nextDouble();
        System.out.print("give Second Number: ");
        double m2 = raj.nextDouble();
        System.out.print("Modules value: ");
        double modules =(m1%m2);
        System.out.println(modules);

    }
}
