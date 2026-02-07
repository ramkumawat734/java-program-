package _2D_Array;

public class maxNumberOfOnesInRow {

    public static void main(String[] args) {

        int num[][] = {{0,0,0,0},
                       {0,0,0,0}};


        int row = 0;
        int n = num.length-1;
        int m = num[0].length-1;

        int i=0;
        int j=m;

         while (i<=n && j>=0){
             if (num[i][j]==1){
                 row =i;
                 j--;
             }
             else {
                 i++;
             }
         }
        System.out.println(row);

    }
}
