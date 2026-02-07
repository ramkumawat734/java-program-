package Array;

import java.util.ArrayList;
import java.util.Arrays;

public class MajorityElement2 {

//    public static ArrayList<Integer> findMajority(int[] arr) {
//
//
//    }


     public  static  int maxSubarraySum(int[] arr) {

         
        int n = arr.length;
        int curr = 0;

        int mx = Integer.MIN_VALUE;

        for(int i =0; i<n; i++){

            for(int j =i; j<n; j++){

                curr = curr +arr[j];

                if(curr>mx){
                    mx = curr;
                }

            }
        }
        return mx;

    }
    public static void main(String[] args) {

//        int num[] = {2, 3, -8, 7, -1, 2, 3};
//        System.out.println(maxSubarraySum(num));

//       int d = (int)(Math.random()*10000);

//        System.out.println(d);

    }
}
