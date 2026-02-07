package Array;

import Queue.Dequeue;

import java.util.*;

public class first_negative_number_window_size_k {

    public  static  int  findMissing(int[] arr) {

        int n = arr.length;

         int z = (arr[n-1]-arr[0])/n;
        double x = Math.ceil(z);

        int d = (int)x;
        System.out.println(d);
        int low = 0;
        int high = n-1;

        int mid = low+(high-low)/2;

        int a = (arr[0]+(mid-low)*d);
        int b = (arr[mid]+(high-mid)*d);

        System.out.println(a);
        System.out.println(b);

        if(a!=arr[mid])return a;


        else if(b!=arr[n-1])return b;

        else return (arr[n-1]+d);
    }

    static List<Integer> firstNegInt(int arr[], int k) {

        Deque<Integer> dq = new ArrayDeque<>();
        ArrayList<Integer> ans = new ArrayList<>();

        int i =0;
        int j = 0;
        int n = arr.length;
        while(j<n){
            if (arr[j]<0)dq.add(arr[j]);

            if ((j-i+1)==k){
               if (dq.isEmpty())ans.add(0);
               else {
                   ans.add(dq.peek());
                   if (arr[i]==dq.peek())dq.remove(arr[i]);
               }
               i++;
            }

            j++;
        }

        return ans;
    }

    public static void main(String[] args) {
     int arr[] = {7 ,10 ,13, 19, 22};


        System.out.println(findMissing(arr));
    }
}

