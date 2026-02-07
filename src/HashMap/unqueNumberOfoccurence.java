package HashMap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class unqueNumberOfoccurence {
//    public static boolean isFrequencyUnique(int[] arr) {

//        HashMap<Integer ,Integer> map = new HashMap<>();
//        HashSet<Integer> set  = new HashSet<>();
//
//        for (int i = 0; i < arr.length; i++) {
//
//            if (map.containsKey(arr[i])) {
//                int val = map.get(arr[i]) + 1;
//                map.put(arr[i], val);
//
//            } else {
//                map.put(arr[i], 1);
//
//            }
//        }
//
//
//        for (int key : map.keySet()){
//            set.add(map.get(key));
//        }
//
//        if (map.size()==set.size())return true;
//
//        return false;
//    }
public static int[] findDuplicates(int[] arr) {

    int ans[] = new int[23];


    ArrayList<Integer> al  = new ArrayList<>();



    HashSet<Integer> set = new HashSet<>();
    Arrays.sort(arr);

    for(int i=0; i<arr.length-1; i++){
        if(arr[i]==arr[i+1]){
            al.add(arr[i]);
            set.add(arr[i]);
        }
    }
     for (int ele:set) System.out.print(ele+" ");
    System.out.println();
    System.out.println(al);
     int i =0;
//    for (int ele: set){
//        System.out.print(ele+" ");
//        ans[i++]=ele;
//    }
    return ans;
}
    public static void main(String[] args) {
      int[] arr = {15 ,13, 13, 3 ,2 ,1 ,2,0, 16, 4, 12, 14, 5 ,11 ,6 ,16, 7 ,9 ,3 ,10, 2, 14, 8};
//        System.out.println(isFrequencyUnique(arr));

        int ans[] =findDuplicates(arr);
//        for (int ele: ans) System.out.println(ele+" ");
    }
}
