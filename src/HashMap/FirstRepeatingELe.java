package HashMap;

import java.util.HashMap;
import java.util.HashSet;

public class FirstRepeatingELe {

    public static int firstRepeated(int[] arr) {

        HashMap<Integer, Integer> map = new HashMap<>();


        for (int ele : arr) {
            if (map.containsKey(ele)) {
                int val = map.get(ele);
                val = val + 1;
                map.put(ele, val);
            } else {
                map.put(ele, 1);
            }
        }

        for (int i=0; i<arr.length; i++){
            int val = map.get(arr[i]);
            if (val>1){
                return (i+1);
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int  arr[] = {1, 5, 3, 4, 3, 5, 6};
        System.out.println(firstRepeated(arr));
    }
//     Arrays.sort(arr1);
//
//        HashSet<Integer> set = new HashSet<>();
//
//        ArrayList<Integer> list = new  ArrayList<>();
//
//        for(int i =0; i<arr2.length; i++){
//            set.add(arr2[i]);
//        }
//
//
//        for(int i =0; i<arr1.length; i++){
//
//            int ele = target-arr1[i];
//
//            if(set.contains(ele)){
//                list.add(arr1[i]);
//                list.add(ele);
//            }
}
