package _2D_Array;

public class searchInFullySortedTwoDMatrix {





    public static  boolean Binary(int [][] mat, int i , int x){

         int low =0;
         int high = mat[0].length-1;

        while (low<=high){

            int mid = low+(high-low)/2;

            if (mat[i][mid]==x){
                return  true;
            }
            else if (mat[i][mid]>x){
                high = mid-1;
            }
            else low = mid+1;
        }

        return false;

    }


    public static boolean searchMatrix(int[][] mat, int x) {


      int idx = 0;


        for (int i =1; i<mat.length; i++){
            if (mat[i][0]<mat[i-1][0]){
               idx = i;
               break;
            }
        }
        int low = idx ;
        for (int i =0; i<mat[0].length; i++){
            if (mat[low-1][i]==x)return true;
        }


        System.out.println(mat.length-1);

        int high = mat[0].length-1;

        while (low<mat.length){
            if (mat[low][0]<=x && mat[low][high]>=x){
                break;
            }   
            else {
                low++;
            }
        }
        System.out.println(low);

       if (low<mat.length){


           boolean flag = Binary(mat,low,x);
           System.out.println(flag);
           return flag;
       }




        return false;
    }

    public static void main(String[] args) {

        int arr[][] = {
                {7 ,8 ,9 ,10},
                {11, 12 ,1 ,2},
                {3 ,4 ,5 ,6}
        };

        System.out.println(searchMatrix(arr,3));
    }
}
