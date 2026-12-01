package basic;

import java.util.Scanner;

public class Largest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt() ;

        // Q. find the largest  number of 3


        //1st type solution
//        int max = a;
//        if(b > max){
//            max = b;
//        }
//        if(c > max){
//            max =c;
//        }
//        System.out.println(max);

        // 2nd type solution
//        int max = 0;
//        if(a>b){
//            max = a;
//        }else
//            max =b;
//        if(c>a){
//            max =c;
//        }
//        System.out.println(max);

        //3rd type solution

        int max =Math.max(c, Math.max(a,b));
        System.out.println(max);

        }
}
