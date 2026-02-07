package basicSortingAlgorithm;

public class selectionSort {
    public static void main(String[] args) {


        int num[] = {3,5,2,1,4};

         int n =  num.length;

        for (int i =0; i<n; i++) {
            int min = Integer.MAX_VALUE;
            int index = -1;
            for (int j = i; j < n; j++) {
                if (num[j] < min) {
                    min = num[j];
                    index = j;
                }
            }

            if (num[i] > min) {
                int temp = num[i]; 
                num[i] = num[index];
                num[index] = temp;
            }
        }

        for (int ele: num) System.out.print(ele+" ");
    }
}
