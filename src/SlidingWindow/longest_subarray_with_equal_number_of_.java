package SlidingWindow;

import java.util.HashMap;

public class longest_subarray_with_equal_number_of_ {

    public static int maxLen(int[] arr) {



        HashMap<Integer,Integer> map = new HashMap<>();

        int maxL = 0;
        int sum =0;

        int n = arr.length;

        for(int i =0; i<n; i++){

            if (arr[i]==0)arr[i]=-1;
             sum = sum+arr[i];

             if (sum==0)maxL = i+1;

            if(map.containsKey(sum)){
                maxL = Math.max(maxL,(i-map.get(sum)));
            }
            else{
                map.put(sum,i);
            }

        }
        return maxL;

    }

    public static void main(String[] args) {

        int arr[] = {1, 0, 1, 1, 1, 0, 0};
        System.out.println(maxLen(arr));
    }
}
