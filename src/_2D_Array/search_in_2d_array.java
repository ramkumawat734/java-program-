package _2D_Array;

public class search_in_2d_array {
    public static void main(String[] args) {

        int num[][]= {{1, 4, 7, 11, 15},
                      {2, 5, 8, 12, 19},
                      {3, 6, 9, 16, 22},
                      {10,13,14,17, 24},
                      {18,21,23,26, 30}};
        int target = 20;
        int i =0;
        int j = num[0].length-1;
        while (i<num.length && j>=0){

            if (num[i][j]==target){
                System.out.print(num[i][j]);
                break;
            }
            else if (num[i][j]<target){
                i++;
            }
            else
                j--;
        }

    }
}
