package Array;

import java.util.Arrays;
import java.util.HashMap;

public class majorityElement {
    static int majorityElement(int arr[]) {

        HashMap<Integer,Integer> map = new HashMap<>();

        for (int ele: arr){
            if (map.containsKey(ele)){
                int val = map.get(ele);
                map.put(ele,val+1);
            }
            else {
                map.put(ele,1);
            }
        }
//        System.out.println(map);
        int major = arr.length/2;

        for (int ele: map.keySet()){
              int val = map.get(ele);
             if (val>major)return ele;
        }

     return -1;
    }
    public static void main(String[] args) {

        int arr[] = {1,1,1,1,1,3,4,5,6};
        System.out.println(   majorityElement(arr));
    }
}
