package basic;

import java.util.Scanner;

public class Rajn {
   public static void main(String[] args) {
       Scanner in =new Scanner(System.in);
       String fruit =in.next();

       switch(fruit){
           case "mango":
               System.out.println("kng of fruit");
               break;
           case "apple":
               System.out.println("it's red colour of fruits");
               break;
           case "banana":
               System.out.println("it's multi-vitamin fruits");
               break;
           case "orange":
               System.out.println("it's Round fruit");
               break;
           case "grapes":
               System.out.println("it's small fruit");
               break;
           default:
               System.out.println("please enter a valid fruit");
       }

    }
}

