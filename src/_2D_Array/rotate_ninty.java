package _2D_Array;

public class rotate_ninty {

    public static void  print(int arr[][]){


        for(int[] ele: arr){
            for (int x: ele){
                System.out.print(x+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[][] = {{1,2,3},{4,5,6},{7,8,9}};
        int m = arr.length;
         print(arr);

        for (int i = 0; i<m; i++){
            for (int j=0; j<i; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
         print(arr);


        for (int i =0; i<m; i++){
            int a =0, b = m-1;
            while (a<b){
                int temp = arr[i][a];
                arr[i][a] = arr[i][b];
                arr[i][b] = temp;
                a++;
                b--;
            }
        }

         print(arr);
    }
}
