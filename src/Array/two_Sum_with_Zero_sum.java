package Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class two_Sum_with_Zero_sum {

    public static ArrayList<ArrayList<Integer>> getPairs(int[] arr) {

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        Arrays.sort(arr);
   //  for (int ele:arr) System.out.print(ele+" ");
       int low =0;
       int high = arr.length-1;

       while (low<high){
          if (arr[low]+arr[high]==0){
              System.out.print(arr[low]+" "+arr[high]);
              low++;
              high--;
          }
          else {
              low++;
              high--;
          }
       }
      return ans;
    }

    public static void main(String[] args) {

//        int arr[] = {6, 1, 8, 0, 4, -9, -1, -10, -6, -5};
//
//      ArrayList<ArrayList<Integer>> ans = getPairs(arr);
//        System.out.println(ans);


        String str = Integer.toString(124);
        char ch = '1';
        int n = Integer.parseInt(String.valueOf(ch));
        System.out.println(n);

    }
}
