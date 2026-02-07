package Array.sumProblems;

import java.util.*;

public class fourSum {

    public static List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>>  ans = new ArrayList<>();

        Arrays.sort(nums);

        
        for (int i =0; i<nums.length-3; i++){
            if (i>0 && nums[i]==nums[i-1])continue;
            for (int j = i+1; j<nums.length-2; j++){
                int low = j+1;
                int high = nums.length-1;
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;
                while (low<high){
                    int sum = nums[i]+nums[j]+nums[low]+nums[high];

                    if (sum==target){
                        List<Integer> list = new ArrayList<>();
                        list.add(nums[i]);
                        list.add(nums[j]);
                        list.add(nums[low]);
                        list.add(nums[high]);
                        ans.add(list);

                        while (low<high && nums[low]==nums[low+1])++low;
                        while (low<high && nums[high]==nums[high-1])--high;
                        low++;
                        high--;
                    }
                    else if (sum<target){
                        low++;
                    }
                    else --high;
                }

            }
        }

        return ans;

    }

    public static void main(String[] args) {

     int nums[] = {1000000000,1000000000,1000000000,1000000000};

        System.out.println(fourSum(nums,0));
    }
}
