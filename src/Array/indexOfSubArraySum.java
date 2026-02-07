package Array;

import java.util.ArrayList;
import java.util.Stack;

public class indexOfSubArraySum {


    static ArrayList<Integer> subarraySum(int[] arr, int target) {

        ArrayList<Integer> list = new ArrayList<>();

        Stack<Integer> st = new Stack<>();
        st.push(10);
         int x = st.peek();
        System.out.println(x);
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println(list);


      int i =0;
      int j = list.size()-1;

      while (i<j) {
          int temp = list.get(i);
          list.set(i, list.get(j));
          list.set(j, temp);
          i++;
          j--;
      }
        System.out.println(list);

//
//        int currSum = 0;
//
//        int i =-1;
//
//        int k =0;
//
//        int n = arr.length;
//
//        boolean flag = false;
//
//        while (i<n){
//
//          if(currSum>target){
//             // System.out.println(currSum);
//              currSum = currSum-arr[k++];
//
//             while(k<=i && i<n){
//                // System.out.println(i);
//                 if (currSum==target){
//                     flag  = true;
//                     list.add(k+1);
//                     list.add(i+1);
//                     return list;
//                 }
//                 else if (currSum<target){
//                     i++;
//                     currSum = currSum+arr[i];
//                     System.out.println(i);
//
//                 }
//                 else {
//                     currSum = currSum-arr[k++];
//                 }
//
//             }
//          }
//          else {
//              i= i+1;
//            currSum = currSum+arr[i];
//
//          }
//        }
        return list;
    }
    public static void main(String[] args) {

        int arr[] = {2,3,1,2,3};
        int target = 69;
//
//       ArrayList<Integer> ans =  subarraySum(arr,target);
//        System.out.println(ans);


        int n = arr.length;

        ArrayList<Integer> list = new ArrayList<>();

        int i =0;

        while(i<n){

              int x = arr[i];
              if(x==(i+1)){
                i++;
            }
            else
            {

                if(x!=arr[x-1]){
                    int temp = arr[i];
                    arr[i]  = arr[(x-1)];
                    arr[(x-1)] =temp;
                }
                else {
                    i++;
                }


            }

        }


        for(int j=0; j<n; j++){
            if((j+1)!=arr[j])list.add(arr[j]);
        }

        System.out.println(list);

    }
}
