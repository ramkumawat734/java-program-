package Array;

import java.util.HashMap;

public class numberWithFrequency {
    public  static  int[] frequencyCount(int[] arr) {
        int n = arr.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] num = new int[n];

        for (int i =0; i<n; i++){
            if (map.containsKey(arr[i])){
                int value = map.get(arr[i])+1;
                map.put(arr[i],value );
            }
            else {
                map.put(arr[i], 1);
            }
        }

        for (int i =0; i<n; i++){
            if (map.containsKey(i+1)){
                int val = map.get(i+1);
                num[i]= val;
            }
            else {
                num[i]= 0;
            }
        }

        for (int ele: num) System.out.print(ele+" ");
        return arr;
    }
    public static void main(String[] args) {

       int  arr[] = {2, 3, 2, 3, 5};

       int ans[] = frequencyCount(arr);

    }
}
