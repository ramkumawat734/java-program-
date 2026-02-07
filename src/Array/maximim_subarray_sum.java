package Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class maximim_subarray_sum {


    public static  ArrayList<Integer> findSubarray(int arr[]) {

     int targetMax = Integer.MIN_VALUE;
     int cs = 0;
     for (int i =0; i<arr.length; i++){

         if (arr[i]>=0) cs = cs+arr[i];

         targetMax = Math.max(cs,targetMax);
         if (arr[i]<0){
             cs =0;
         }
     }



        HashMap<Integer, Integer> map = new HashMap<>();

       ArrayList<Integer> ans = new ArrayList<>();


         map.put(arr[0], 0);
         int k = targetMax;

        int ps = 0;
        for (int i =0; i<arr.length; i++){
            ps = ps+ arr[i];
            int val = ps-k;

            if (ps==k){
                System.out.println("i :" +i);
               for (int j =0; j<=i; j++){
                   ans.add(arr[j]);
               }
                return ans;
            }

            else if (map.containsKey(val)){
                int idx = map.get(val);

                for (int j =idx+1; j<=i; j++){
                    ans.add(arr[j]);
                }
                return ans;

            }

            else if (!map.containsKey(ps)){
                map.put(ps,i);
            }

        }
        ans.add(-1);
        return ans;
    }


    public static  int[] twoRepeated(int[] arr) {

        HashSet<Integer> set = new HashSet<>();
        int ans[] = new int[2];
        int k =0;
        for (int i =0; i<arr.length; i++){
            if (set.contains(arr[i])){
                ans[k++] = arr[i];
            }
            else set.add(arr[i]);
        }



        return ans;

    }

    static int[] replaceWithRank(int arr[], int N) {

        HashMap<Integer, Integer> map = new HashMap<>();


        int num[] = new int[N];

        int ans[] = new int[N];

        for(int i=0; i<N; i++){
            num[i] = arr[i];
        }

        Arrays.sort(num);
          int k =1;
        for(int i =0; i<N; i++){
            if(!map.containsKey(num[i])){
                map.put(num[i],k++);
            }

        }

        System.out.println(map);
        for(int i=0; i<N; i++){
            int val = map.get(arr[i]);
            ans[i] = val;
        }

        return  ans;

    }


    public static void main(String[] args) {

        int arr[] = {2,2,1,6};
         int [] ans = replaceWithRank(arr , 4);
         for (int ele: ans) System.out.print(ele+ " ");

    }
}
