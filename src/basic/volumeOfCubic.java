package basic;

import java.util.Scanner;

public class volumeOfCubic {
    public static void main(String[] args) {
        Scanner raj = new Scanner(System.in);
        System.out.print("Enter the lenght of cube: ");
        double a = raj.nextDouble();
        System.out.print("Total volume of cube: ");
        Double volume = a*a*a;
        System.out.println(volume);
    }
}
