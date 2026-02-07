package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class Alternative_Sorting {
    public static int Max(int i, int[] num) {
        int index = -1;
        int mn = Integer.MIN_VALUE;
        int n = num.length;
        for (int j = i; j < n; j++) {
            if (num[j] > mn) {
                mn = num[j];
                index = j;
            }
        }
        return index;
    }


    public static int Min(int i, int[] num) {
        int ind = -1;
        int mn = Integer.MAX_VALUE;
        int n = num.length;
        for (int j = i; j < n; j++) {
            if (num[j] < mn) {
                mn = num[j];
                ind = j;
            }
        }
        return ind;
    }

    public static void  alternateSort(int[] arr) {




        int i = 0;
        int j = 1;

        while ( j < arr.length) {
            int mn = Min(i, arr);
            int mx = Max(i, arr);
//
//            System.out.println(mx);
//            System.out.println(mn);


            int temp2 = arr[j];
            arr[j] = arr[mn];
            arr[mn] = arr[j];

            int temp1 = arr[i];
            arr[i] = arr[mx];
            arr[mx] = arr[i];


            i = i + 2;
            j = j + 2;
        }

    }

        public static void main (String[]args){


            ArrayList<Integer> num = new ArrayList<>();
            num.add(1);
            num.add(6);
            num.add(2);
            num.add(3);


            for(int ele: num) System.out.print(ele+" ");
//           int arr[] = {7, 1, 2, 3, 4, 5, 6};
//
//           ArrayList<Integer> ans = new ArrayList<>();
//            Arrays.sort(arr);
//            int low =0;
//            int  high = arr.length-1;
//
//            int k =0;
//            while (low<= high){
//
//                if (low==high) {
//                   ans.add(k, arr[low]);
//                    break;
//                }
//                 ans.add(k++,  arr[high--]);
//                 ans.add(k++, arr[low++]);
       //     }
        }
}
