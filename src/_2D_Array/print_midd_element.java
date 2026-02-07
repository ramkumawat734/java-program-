package _2D_Array;

public class print_midd_element {
    public static void main(String[] args) {

        int num[][] = {{1, 2, 3, 4, 5},
                       {3, 4, 5, 6, 7},
                       {7, 6, 5, 4, 3},
                       {8, 7, 6, 5, 4},
                      {1, 2, 37, 8, 0}};
        
         int m = num.length/2;
          for (int i =0; i<num.length; i++){
              for (int j =0; j<num.length; j++){
                if (j==2 || i==2){
                    System.out.print(num[i][j]+" ");
                }
                else System.out.print(" "+" ");
              }
              System.out.println();
          }

    }
}
