package _2D_Array;

public class leedcode_73 {
    public static void main(String[] args) {
        int num[][] = {{1, 1, 1,4,1},
                       {1, 0, 1,4,1},
                       {1, 1, 1,3,1},
                       {2, 1, 1,1,0}};

         int m = num.length;
         int n = num[0].length;

         for (int i =1; i<m; i++){
             for (int j =1; j<n; j++){
                 if (num[i][j]==0){
                     num[i][0] = 0;
                     num[0][j]= 0;
                 }
             }
         }
        for (int i =0;i<m; i++){
            if (num[i][0]==0){
                for (int j =1; j<n; j++){
                    num[i][j]=0;
                }
            }
        }

        for (int j =0; j<n; j++){
            if (num[0][j]==0){
                for (int i =1; i<m; i++){
                    num[i][j]=0;
                }
            }
        }

        for (int i =0; i<m; i++){
            for (int j =0; j<n; j++)
            {
                System.out.print(num[i][j]+" ");
            }
            System.out.println();
        }
    }}