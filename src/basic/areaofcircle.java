package basic;

import java.util.Scanner;

public class areaofcircle {
    public static void main(String[] args) {
        Scanner raj = new Scanner(System.in);
        System.out.print("Enter the radius of circle:  ");
        double y = raj.nextDouble();
        double area = 3.141*y*y;
        System.out.print("total area of circle:  ");

        System.out.println(area);
    }
}
