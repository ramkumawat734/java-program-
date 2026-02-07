package Array.sumProblems;

public class CountSpecialQuadruplets {

    public static int countQuadruplets(int[] nums) {

        int count=0;


        for (int i =0; i<nums.length-3;  i++){
            for (int j = i+1; j<nums.length-2; j++){
                for (int k = j+1; k<nums.length-1; k++){
                    int low = k+1;
                    while (low<nums.length){
                        int sum = nums[i]+nums[j]+nums[k];
                        if (sum==nums[low]){
                            ++count;
                        }
                        ++low;
                    }
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {

       int nums[] = {1,1,1,3,5};
        System.out.println(countQuadruplets(nums));

    }
}
