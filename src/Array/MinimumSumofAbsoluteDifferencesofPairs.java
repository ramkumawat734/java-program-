package Array;

import java.util.Arrays;

public class MinimumSumofAbsoluteDifferencesofPairs {

   public static long findMinSum(int[] A, int[] B, int N) {

       Arrays.sort(A);
      Arrays.sort(B);

      int i =0;
      int j =0;

      long ans =0;
      while (i<A.length){

          int diff = Math.abs(A[i]-B[j]);
          ans = ans+(long)diff;
          i++;
          j++;
      }

      return ans;
    }

    public static void main(String[] args) {

      int[]  A = {4,1,8,7};
       int [] B = {2,3,6,5};

        System.out.println(findMinSum(A,B,4));
    }
}
