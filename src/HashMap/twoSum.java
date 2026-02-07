package HashMap;

import java.util.HashMap;

public class twoSum {
     public  static boolean  twoSum(int arr[], int target) {

         HashMap<Integer,Integer> map = new HashMap<>();
         int n= arr.length;
         for (int i =0; i<n; i++){
             int rem = target - arr[i];
             if (map.containsKey(rem)){
                 return true;
             }
             else {
                 map.put(arr[i],i);
             }
         }

        return false;
    }
    public static void main(String[] args) {
       int arr[] = {1, 4, 45, 6, 10, 8};
       int target = 16;

        System.out.println(twoSum(arr, target));

    }
}
