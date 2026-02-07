package ArrayList;

import java.util.ArrayList;

public class basic {
  //  public static ArrayList<Integer> findMajority(ArrayList<Integer> nums) {

//         ArrayList<Integer> num = new ArrayList<>()
//        int n = nums.size();
//
//        int a = n/3;
//
//        for(int i = 0; i<n; i++){
//           num.set(num.get(i), num.get(i)++);
//        }
//
//        ArrayList<Integer> ans = new ArrayList<>();
//
//        for(int i =0; i<num.length; i++){
//            if(num[i]>a)ans.add(i);
//        }

//        return ans;
 //   }
    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();
        //System.out.println(arr.get(0));
         int num[] = {1,2,3,4,5};
        for (int i =0; i<num.length; i++){
            arr.add(i,num[i]);
        }

        System.out.println(arr.set(6,88));
        System.out.println(arr.get(6));

      // ArrayList<Integer>  ans = findMajority(arr);
//        for(int i =0; i<ans.size(); i++){
//            System.out.print(ans.get(i)+++" ");
//        }
    }
}
