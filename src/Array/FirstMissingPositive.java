package Array;

import java.util.HashSet;

public class FirstMissingPositive {
    public  static int firstMissingPositive(int[] nums) {

        HashSet<Integer> set  = new HashSet<>();

        for (int i =0; i<nums.length; i++){
            set.add(nums[i]);
        }

         int i =1;
        while (i<=nums.length){
            if (set.contains(i))i++;
            else  return i;
        }
       return 1;
    }
    public static void main(String[] args) {
       int num[] ={1,2,0};
        System.out.println(firstMissingPositive(num));
    }
}
