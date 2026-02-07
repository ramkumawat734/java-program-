package Array;

import java.util.HashMap;

public class twoSumWithPairSum {


   static boolean  twoSum(int arr[], int target) {

       boolean flag = false;

       HashMap<Integer, Integer> map = new HashMap<>();

       for(int i =0; i<arr.length; i++){
           map.put(i,arr[i]);
       }

       for (int i =0; i<arr.length; i++){

           int needEle = target-arr[i];
           map.remove(i,needEle);

           if (map.containsValue(needEle)){
               flag = true;
           }
       }
       return flag;
    }

    public static void main(String[] args) {
        int arr[] = {0, -1, 2, -3, 1};

        int target = -2;
        System.out.println(twoSum(arr,target));



    }
}
