package Array;

import java.util.ArrayList;

public class returnINGroup {
    static void reverseInGroups(ArrayList<Long> arr, int k) {
        int m = k;
        int n = arr.size();
        long low = 0;
        long high = arr.size() - 1;
        if (k >= arr.size()) {
            while (low <= high) {
                long temp = (long) arr.get((int) low);
                arr.set((int) low, (long) arr.get((int) high));
                arr.set((int) high, temp);
                ++low;
                --high;
            }
        }

        else {

            while (k<n){
                high = k-1;
                while (low <= high) {
                    long temp = (long) arr.get((int) low);
                    arr.set((int) low, (long) arr.get((int) high));
                    arr.set((int) high, temp);
                    ++low;
                    --high;
                }
                low = k;
                k= k+m;
            }
            high = n-1;
            while (low <= high) {
                long temp = (long) arr.get((int) low);
                arr.set((int) low, (long) arr.get((int) high));
                arr.set((int) high, temp);
                ++low;
                --high;
            }

        }
        for (long ele: arr) System.out.print(ele+" ");

    }
    public static void main(String[] args) {

        int num[] ={1,3,22,33,66,99,99,6,5,7,6};
        ArrayList<Long> arr = new ArrayList<>();

        for (int ele: num){
            arr.add((long)ele);
        }

        reverseInGroups(arr,4);

    }
}
