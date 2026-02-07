package _2D_Array;

public class spiral {
    public static void main(String[] args) {

         int num[][] = {{1, 2, 3, 4 , 5},
                        {6, 7, 8, 9, 10},
                        {11,12,13,14,15}};

          int minr =0, maxr = num.length-1;
          int minc= 0, maxc= num[0].length-1;

          while (minr<=maxr && minc<=maxc){

              // left to right
              for (int j= minc; j<=maxc; j++){
                  System.out.print(num[minr][j]+" ");
              }
              minr++;


              // top to bottom
              if(minr>maxr || minc>maxc)break;
              for (int i =minr; i<=maxr; i++ ){
                  System.out.print(num[i][maxc]+" ");
              }
              maxc--;

              // bottom right to left

              if(minr>maxr || minc>maxc)break;
              for (int j= maxc; j>=minc; j--){
                  System.out.print(num[maxr][j]+" ");
              }
              maxr--;

             // bottom to top

              if(minr>maxr || minc>maxc)break;
             for (int i = maxr; i>=minr; i--){
                 System.out.print(num[i][minc]+" ");
             }
             minc++;

          }

    }
}
