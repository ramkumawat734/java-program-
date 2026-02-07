package Array;

import java.util.HashMap;

public class longest_subarray_sum_k {

    public  static  int longestSubarray(int[] arr, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(arr[0], 0);


        int mx = 0;
        int ps = arr[0];
        for (int i =1; i<arr.length; i++){
            ps = ps+ arr[i];
            int val = ps-k;

            if (ps ==k){
                mx = Math.max((i+1),mx);
                if (!map.containsKey(ps)){
                    map.put(ps,i);
                }
            }

           else if (map.containsKey(val)){
                int idx = map.get(val);
                mx = Math.max((i-idx),mx);

                if (!map.containsKey(ps)){
                    map.put(ps,i);
                }
            }

            else if (!map.containsKey(ps)){
                map.put(ps,i);
            }

        }
        return mx;

    }

    public static void main(String[] args) {
      int arr[] = {10, -10, 20, 30};
      int target = 5;
        System.out.println(longestSubarray(arr,target));
    }
}
