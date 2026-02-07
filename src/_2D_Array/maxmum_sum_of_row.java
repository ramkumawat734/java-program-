package _2D_Array;

public class maxmum_sum_of_row {
    public static void main(String[] args) {

        int num[][] = {{1,3,5,7},
                       {3,4,7,8},
                       {1,4,12,3}};

        System.out.println(maxSum(num));
    }

    public static int maxSum(int[][] num) {

            int sum =0;
            int row =-1;
            int max = Integer.MIN_VALUE;
            for (int i =0; i<num.length; i++){
                sum =0;
                for (int j=0; j<num[0].length; j++){
                    sum = sum+num[i][j];

                }
                System.out.println(sum);
                if (max<sum){
                    row = i;
                    max = sum;
                }
            }

        return row+1;
    }
}
