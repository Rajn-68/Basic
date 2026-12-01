package basic;

import java.util.Scanner;

public class Sum {
    public static void main(String[]args){


//        int num1 = 255;
//        int num2 = 555;
//        int sum = num1+num2;
//        System.out.println(sum + " total value of sum");


            Scanner input =new Scanner(System.in);
            int num1 = input.nextInt();
            int num2 = input.nextInt();
            int sum = num1+num2;
        System.out.println("sum = "+ sum);
    }
}
