package Array;

import java.util.HashMap;

public class leetCode_twoSum {
    public static int[] twoSum(int[] num, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();
       int replace = Integer.MIN_VALUE;
        for (int i=0; i<num.length; i++){
            map.put(i, num[i]);
        }
//        System.out.println(map);
        int ans[] = {0,0};

        int low =0;
        int secondTar= 0;

        while (low<num.length){
            int val = target-num[low];
            map.put(low, replace);
            num[low] = replace;
            if (map.containsValue(val)){
                ans[0]= low;
//                System.out.println("chech hui hai ");
                secondTar = val;
                break;
            }
            else {
                low++;
            }
        }
//        System.out.println("val:"+secondTar);
//        System.out.println(map);

       for (int i =low; i<num.length; i++){
           if (num[i]==secondTar){
//               System.out.println(i);
//               System.out.println("me bhi huaa hun bhai");
               ans[1] = i;
               break;
           }
       }
//        System.out.println(ans[0]+" "+ans[1]);

         return ans;

    }
    public static void main(String[] args) {
//       int[] nums = {2,7,11,15};
//        int target = 9;
//        int ans[] = twoSum(nums, target);
//
//        for (int ele: ans) System.out.print(ele+" ");


        int num[] = {9,8,7,6,5,4,3,2,1};

         for (int i =1; i<num.length; i++){
             for (int  j =i; j>=1; j--){
                 if (num[j]<num[j-1]){
                     int temp = num[j];
                     num[j] = num[j-1];
                     num[j-1] = temp;
                 }
             }
         }

        for (int ele: num) System.out.print(ele+" ");
    }
}
