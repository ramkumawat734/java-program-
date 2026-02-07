package Array;

import java.util.ArrayList;
import java.util.Random;

public class IndexesofSubarraySum {

    static ArrayList<Integer> subarraySum(int[] arr, int target) {

        ArrayList<Integer> ans = new ArrayList<>();
        int sum =0;
        int j =0;
        int n = arr.length;
        for (int i =0; i<arr.length; i++){
            sum = sum + arr[i];
            while (sum>target && j<n){
                sum = sum-arr[j];
                j++;
            }
            if (sum== target){
               ans.add(i+1);
               ans.add(j+1);
               return ans;
            }
        }
        ans.add(-1);
        return ans;
    }


    public static void main(String[] args) {

       int  arr[] = {5, 3, 4};
       int target = 2;
        System.out.println(subarraySum(arr,target));


    }
}
