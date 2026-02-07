package Array;

import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

public class k_sized_subarray_mx {

    public static ArrayList<Integer> maxOfSubarrays(int[] arr, int k) {

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        ArrayList<Integer> ans = new  ArrayList<>();
         int i =0;
         int  j = 0;
         int n = arr.length;
         while (j<n){
             maxHeap.add(arr[j]);
             if((j-i+1)==k){
                ans.add(maxHeap.peek());
                 maxHeap.remove(arr[i]);
               i++;
             }
             j++;

         }
     return ans;
    }
    public static void main(String[] args) {

        int  arr[] = {1, 2, 3, 1, 4, 5, 2, 3, 6};
        int  k = 3;

        System.out.println(maxOfSubarrays(arr,k));



    }
}
