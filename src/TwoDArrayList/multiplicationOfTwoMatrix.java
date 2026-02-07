package TwoDArrayList;

import java.util.ArrayList;

public class multiplicationOfTwoMatrix {
    public static void main(String[] args) {

        int a[][] =  {{1,2},
                     { 3,4}};

        int b[][] = {{5,6}
                    ,{7,8}};

        int [][]ans = new int[a[0].length][b.length];
         for (int i =0; i<a[0].length; i++){
             for (int j =0; j<b.length; j++) {
                 for (int k =0; k<a.length; k++){

                     ans[i][j] +=a[i][k]*b[k][j];
                 }
                 System.out.print(ans[i][j]+" ");
             }
             System.out.println();

         }



    }
}
