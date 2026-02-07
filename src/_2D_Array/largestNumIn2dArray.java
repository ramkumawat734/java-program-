package _2D_Array;

public class largestNumIn2dArray {
    public static void main(String[] args) {
//
//        int arr[][] = {{1,2,3},{55,43,65},{12,43,66}};
//
//        int mx = Integer.MIN_VALUE;
//         int sum =0;
//        for (int[] ele: arr){
//            for (int x: ele){
//               sum = sum +x;
//            }
//        }
//        System.out.println(sum);

//   write a program to add two matrix



//       int num1[][]={{1,2,3},{4,5,6},{7,8,9}};
//       int num2[][] = {{1,2,3},{4,5,6},{7,8,9}};
//
//       int m= num1.length;
//       int n = num2[0].length;
//
//       int sum[][] = new int [m][n];
//
//       for (int i =0; i<m; i++){
//           for (int j=0; j<n; j++){
//               sum[i][j] = num1[i][j] + num2[i][j];
//           }
//       }
//


        // tranpose  matrix

        int num1[][]={{1,2,3},
                      {4,5,6},
                      {7,8,9}};
         int num[][] = new int[3][3];
          for (int i =0; i<3; i++){
              for (int j =0; j<3; j++){
                 num[i][j] = num1[j][i];
              }
              System.out.println();
          }

         for (int i =0; i<3; i++){
             int a =0, b=2;
             while (b>=0){
                 int temp = num[i][a];
                 num[i][a] = num[i][b];
                 num[i][b] = temp;
             }
         }

//             int k = 2;
//            for (int i =0; i<3; i++){
//                k =2;
//                for (int j =0; j<3; j++){
//                    num1[i][j]=num1[i][k--];
//                }
//            }





    }
}
