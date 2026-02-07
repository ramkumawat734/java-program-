package HashMap;

import java.util.HashMap;

public class moreThanNbyKOccurence {
    public static void main(String[] args) {

        HashMap<Integer, Integer> ans = new HashMap<>();
         int[] arr = {1,1,2,2,2,2,3,3,3};
         int n = arr.length;

         for (int i =0; i<n; i++){
             if (ans.containsKey(arr[i])){
                 int val = ans.get(arr[i])+1;
                 ans.put(arr[i],val);
             }
             else {
                 ans.put(arr[i],1 );
             }
         }
        System.out.println(ans);

         for (int ele: ans.keySet()){
             ans.get(ele);
         }

    }
}
