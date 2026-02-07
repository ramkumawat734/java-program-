package Array;

import java.util.Arrays;
import java.util.HashMap;

public class Count_Pair_That_Complete_A_Day {


    public static int maxOperations(int[] nums, int k) {


        int count =0;

        Arrays.sort(nums);


        int low =0;
        int high = nums.length-1;

        while(low<high){

            if (nums[low]+nums[high]==k){
                count++;
                low++;
                high--;
            }
            else if (nums[low]+nums[high]>k)high--;
            else low++;
        }


        return count;
    }

    public static int countCompleteDayPairs(int[] hours) {

         int ans = 0;
         HashMap<Integer,Integer> map = new HashMap<>();


         int zeros = 0;
         int k = 0;

         for (int i =0; i<hours.length; i++){
             int mod = hours[i]%24;
             if (mod==0){
                 hours[i]= mod;
                 zeros++;
             }
             else{
                 hours[i]= mod;
             }
         }



         for (int i =0; i<hours.length; i++){
             if (hours[i]!=0){
                 hours[k++]=hours[i];
             }
         }


         if (zeros>1)ans=ans+(zeros*(zeros-1)/2);

        System.out.println(k);

         for (int i =0; i<k; i++){
             int rem = 24-hours[i];
             if (map.containsKey(rem)){
                 System.out.println("ha bahi");
                 int freq = map.get(rem);
                 ans = ans+freq;
                 map.put(rem,freq+1);
             }
             else {
                 map.put(hours[i],1);
             }
         }


//         for (int ele: hours){
//
//             if (ele!=0){
//
//             }
//                 if(map.containsKey(rem)){
//                     int freq = map.get(rem);
//                     System.out.println("ha bahi");
//                     ans = ans+freq;
//                     map.put(rem,freq+1);
//                 }
//                 else if (map.containsKey(ele)){
//                     int freq = map.get(ele);
//                     map.put(ele,freq+1);
//                 }
//                 else map.put(rem,1);
//
//         }
         return ans;

    }
    public static void main(String[] args) {

       int[] arr = {3,1,3,4,3};
        System.out.println(maxOperations(arr,5));
    }
}
