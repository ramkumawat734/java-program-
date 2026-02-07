package Array;

import java.util.Arrays;

public class majorityElelment {

    static int majority(int num[]) {
        Arrays.sort(num);
        int low =0;
        int high = num.length-1;

        while(low<=high){
            int mid = low+(high-low)/2;

            if(num[mid]==num[low])return num[mid];
            else if(num[mid]==num[high])return num[mid];
            else return -1;
        }
        return -1;
    }
    public static void main(String[] args) {
          int num[] = {2,1,3};
        System.out.println(majority(num));
    }
}
