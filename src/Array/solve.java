package Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class solve {

    public static ArrayList<ArrayList<Integer>> getPairs(int[] arr) {

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        HashSet<ArrayList<Integer>> set = new HashSet<>();
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);

        int n = arr.length-1;

        int i =0;
        int j = n;

        while(i<j){

            int sum = arr[i]+arr[j];


            if((sum==0)) {
                System.out.println(arr[i] + arr[j]);
                ArrayList<Integer> temp = new ArrayList<>();
                    temp.add(arr[i]);
                    temp.add(arr[j]);
                    list.add(temp);
                    set.add(temp);

//                System.out.println(list);
//                System.out.println(i + " " + j);
                ++i;
                --j;
            }

                else if (sum>0)--j;
                else ++i;

            }


          for (int l =0; l<list.size(); l++){
              if (set.contains(list.get(l))){
                  ans.add(list.get(l));
                  set.remove(list.get(l));
              }
          }

        return list;
    }



    public static int longestSubarray(int[] arr, int k) {

        int low=0;
        int high = arr.length-1;

        int ans = -1;

        while(low<=high){

            int mid = low+(high-low)/2;
         //   System.out.println(mid);
            if(arr[mid]==k){
                ans = mid;
                high = mid-1;
            }

            else if(arr[mid]>k)high=mid-1;

            else low = mid+1;
        }

        return ans;
    }

    public static void main(String[] args) {


        int[] arr = {-8 ,-10 ,-10, -10, 10 ,6 ,1 ,10};

        getPairs(arr);

        String s = "Ram";
        char ch = s.charAt(0);
        String st  = new String(String.valueOf(ch));
        System.out.println(st);





//
//                {1,1,1,1},
//                {1,1,1,1},
//                {1,1,1,1},
//                {1,1,1,1},
//
//        };
//         int n = arr.length-1;
//        System.out.println(n);
//        int sum =0;
//
//        for (int i=0; i<arr.length; i++){
//            if (i==n)sum = sum+arr[i][n--];
//            else sum = sum+arr[i][i]+arr[i][n--];
//
//        }
//        System.out.println(sum);
////        for (int )
//    }
    }
}
