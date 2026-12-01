package basic.Array;

public class Arraybasics {
    public static void main(String[] args) {
        int[] arr = {5, 65, 68, 2, 47, 33};
/*FIRST METHOD*/
        /*System.out.println(x[2]);*/

        /*SECOND METHOD*/
       /* for (int i=0; i<=5; i++){
            System.out.println(arr[i] + " ");
        }*/

        /*THIRD METHOD*/
        int i=0;
        while (i<=5) {
            System.out.print(arr[i] + " ");
            i++;
        }
    }
}