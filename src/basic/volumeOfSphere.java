package basic;

import java.util.Scanner;

public class volumeOfSphere {
    public static void main(String[] args) {
        Scanner raj = new Scanner(System. in);
        System.out.print("Enter the radius of sphere: ");
        double r = raj.nextDouble();
        System.out.print("volume of sphere: ");
        double volume = 1.333*3.141*r*r*r;
        System.out.println(volume);

    }
}
