package basicSortingAlgorithm;

public class insertionSort {
    public  static   void  swap(int num[], int n, int m){
        int temp = num[n];
        num[n] = num[m];
        num[m] = temp;
    }

    public static void main(String[] args) {

        int num[] = {12,1,4,22,4,5};
         int n = num.length;
        for (int i =1; i<n; i++){
            for (int j =i; j>=1; j--){
                if (num[j]<num[j-1])swap(num,j,j-1);
                else break;
             }
        }

        for (int i =0; i<n; i++){
            System.out.print(num[i]+" ");
        }

    }
}
