package Array;

import java.util.Arrays;

public class kthele {


    public static int kthSmallest(int[] arr, int k) {

        int n = arr.length;

        int max = Integer.MIN_VALUE;

        for(int i =0; i<n; i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }

        int[] ans = new int[max+1];


        for(int j =0; j<n; j++){
            int ele = arr[j];
            ans[ele] = ele;
        }
        int count =0;
        for(int m =0; m<ans.length; m++){
            if(ans[m]!=0)count++;
            if (count==k)return ans[m];

        }
        return -1;
    }
    public static void main(String[] args) {

        int[] ans = {7 ,10 ,4, 3 ,20 ,15};
        int k =2;

        Arrays.sort(ans);
        System.out.println(kthSmallest(ans,k));
    }
}
