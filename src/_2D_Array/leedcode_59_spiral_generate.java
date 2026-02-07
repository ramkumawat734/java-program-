package _2D_Array;

public class leedcode_59_spiral_generate {

     public static int[][]  generateMatrix(int n) {

         int ans[][] = new int[n][n];

         int m =1;

         int minr = 0, maxr = n-1;
         int minc = 0, maxc = n-1;

         while (minr<=maxr && minc<=maxc){

             for (int j = minc; j<=maxc; j++){
                 ans[minr][j] = m++;
             }
             minr++;

             if(minr>maxr || minc>maxc)break;

             for (int i = minr; i<=maxr;  i++){
                 ans[i][maxc]= m++;
             }
             maxc--;

             if(minr>maxr || minc>maxc)break;

             for (int  i = maxc; i>=minc; i--){
                 ans[maxr][i]= m++;
             }
             maxr--;

             if(minr>maxr || minc>maxc)break;
             for (int i = maxr; i>=minr; i--){
                 ans[i][minc]= m++;
             }
             minc++;
         }
          return ans;
    }

    public static void main(String[] args) {

         int n = 4 ;
         int arr[][] =generateMatrix(n);

         for(int ele[]: arr){
             for (int x: ele){
                 System.out.print(x+" ");
             }
             System.out.println();
         }

    }
}
