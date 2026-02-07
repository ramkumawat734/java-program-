package basicSortingAlgorithm;

public class bubbleSort {
    public static void main(String[] args) {

        int num[] = {1,44,33,22,12,55,67,11};
           int n = num.length;
        for (int i =0; i<n; i++){
            for (int j =0; j<n-i-1; j++){
                if (num[j]<num[j+1]){
                    int temp = num[j];
                    num[j] = num[j+1];
                    num[j+1] = temp;
                }
            }
        }

        for (int ele:num)
            System.out.print(ele+" ");
    }
}
