package Array;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Stack;

public class alternate {
   public static void rearrange(ArrayList<Integer> arr) {
     int n = arr.size();
       ArrayList<Integer> positive = new ArrayList<>();
       ArrayList<Integer> negative = new ArrayList<>();


       for (int i =0; i<n; i++){
           int ele = arr.get(i);
           if (ele<0)negative.add(ele);
           else  positive.add(ele);
       }
       arr.removeAll(arr);

     //  System.out.println(positive);
       //System.out.println(negative);
       int low =0;
       int high = 0;
        while (low<positive.size() && high<negative.size()){
//            arr.remove(r++);
//            arr.remove(r++);
            arr.add(positive.get(low++));
            arr.add(negative.get(high++));
        }

        for (int i=low; i<positive.size(); i++){
           // arr.remove(r++);
            arr.add(positive.get(i));
        }
        for (int j =high ; j<negative.size(); j++){
           // arr.remove(r++);
            arr.add(negative.get(j));
        }
      // System.out.println(arr);


    }

    public static ArrayList<Integer> nextLargerElement(int[] arr) {

        int lastIndex = arr.length-1;
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Integer> st = new Stack<>();

        st.push(arr[lastIndex--]);
        ans.add(-1);

        for(int i=lastIndex; i>=0; i--){

            while(!st.isEmpty() && arr[i]>st.peek() ){
                st.pop();
            }
            if (st.isEmpty()){
                ans.add(-1);
                st.push(arr[i]);
            }
            if(arr[i]<st.peek()){
                ans.add(st.peek());
                st.push(arr[i]);
            }
        }

        return ans;
    }

    public static void main(String[] args) {


       int arr[] = {6,8,0,1,3,-1,-2};
//       ArrayList<Integer>ans =nextLargerElement(arr);
//       for (int ele:ans) System.out.print(ele+" ");

        HashSet<Integer> set = new HashSet<>();

        int count = 1;

        // we have to put all values of arrays in our set

        for(int i=0; i<arr.length; i++){
            if(arr[i]>0){
                set.add(arr[i]);
            }
        }
        System.out.println(set);
        for(int i=0; i<arr.length; i++){
            if(arr[i]>0){
                if(set.contains(count)){
                    count++;
                }
                else{
                    System.out.println(count);
                    break;
                }
            }
        }

//       ArrayList<Integer> al = new ArrayList<>();
//       al.add(10);
//       al.add(20);
//       al.add(-1);
//       al.add(-2);
//       al.add(-3);
//       al.add(-4);
//       al.add(-5);
//
//        System.out.println(al); // 10,-1,20,-2,-3,-4,-5
//        rearrange(al);
//        System.out.println(al);


    }
}