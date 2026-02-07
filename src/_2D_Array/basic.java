package _2D_Array;

import java.util.Scanner;

public class basic {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter your element:");
        int arr[][] = new int[3][3];

         for(int i =0; i<3; i++) {
             for (int j =0; j<3; j++){
                 arr[i][j] = sc.nextInt();
             }
         }

         for (int[] ele: arr)
         {
             for (int x: ele){
                 System.out.print(x+" ");
             }
             System.out.println();
         }

    }
}
