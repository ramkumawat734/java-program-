package _2D_Array;

public class transpose_Matrix {
    public static void main(String[] args) {


        int arr[][] = {{2,3,4},{5,6,7},{8,9,10}};

          for (int[] ele: arr){
              for (int x: ele){
                  System.out.print(x+" ");
              }
              System.out.println();
          }
       System.out.println();
        int m = arr.length;
         int n = arr[0].length;


           for(int i =0; i<m; i++){
                for (int j = 0; j<i; j++){
                    int temp = arr[i][j];
                    arr[i][j] = arr[j][i];
                    arr[j][i] = temp;
                }
           }


           for (int[] ele: arr){
               for (int x: ele){
                   System.out.print(x+" ");
               }
               System.out.println();
           }
    }
}
