package String;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;

public class CountOccurencesofAnagrams {



    public static ArrayList<Integer> maxOfSubarrays(int[] arr, int k) {

        ArrayList<Integer> ansList = new ArrayList<>();

        Deque<Integer> dq = new LinkedList<>();

        int i =0;
        int j = 0;
        int n = arr.length;

        while (j<n){

            if (!dq.isEmpty()){
                if (arr[j]>dq.getFirst()){
                    dq.removeFirst();
                    dq.add(arr[j]);
                }
                else dq.add(arr[j]);
            }

            if (dq.isEmpty())dq.add(arr[j]);

            if (j<k)j++;

            else if (j-i+1==k) {
                ansList.add(dq.getFirst());
                if (arr[i]==dq.getFirst())dq.removeFirst();

                i++;
                j++;
            }


        }



    return ansList;
    }

    public static void main(String[] args) {

       int  arr[] = {1, 2, 3, 1, 4, 5, 2, 3, 6};
       int k = 3;
        System.out.println(maxOfSubarrays(arr,k));
    }
}
