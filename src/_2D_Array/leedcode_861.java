package _2D_Array;

public class leedcode_861 {
    public  static  int binarySum(int n){
        String str = Integer.toString(n);
        int dec = Integer.parseInt(str,2);
        return dec;
    }

    public static int matrixScore(int num[][]){

        int m = num.length;
        int n = num[0].length;

        for (int i =0; i<m; i++){
            if (num[i][0]==0){
                for (int j =0; j<n; j++){
                    if (num[i][j]==0){
                        num[i][j] = 1;
                    }
                    else
                        num[i][j] = 0;
                }
            }
        }

        for (int j =1; j<n; j++){
            int noOfZero=0, noOfone=0;
           for (int i =0; i<m; i++){
               if (num[i][j]==0)noOfZero++;
               else noOfone++;
           }
            if (noOfZero > noOfone) {
           for (int i =0; i<m; i++){
               if (num[i][j]==0)num[i][j]=1;
               else num[i][j]= 0;
               }
            }
        }
       int sum =0;
        int totol =0;
        for (int i =0; i<m; i++){
            sum=0;
            for (int j =0; j<n; j++){
                sum = sum*10+num[i][j];
            }
            totol = totol+binarySum(sum);
        }
        for (int i =0; i<m; i++){
            for (int j =0; j<n; j++){
                System.out.print(num[i][j]+" ");
            }
            System.out.println();
        }
    return totol;
    }

    public static void main(String[] args) {

        int num[][] =   {{0,0,1,1},
                        { 1,0,1,0},
                        { 1,1,0,0}};

        System.out.println(matrixScore(num));

    }
}
