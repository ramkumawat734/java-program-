package _2D_Array;

public class digonal_printing {
    public static void main(String[] args) {

      int num[][];
      num = new int[5][];

      for (int i =0; i<num.length; i++){
          for (int j=0; j<num[0].length; j++){
              System.out.print(num[i][j]);
            }
      }

        }
}
