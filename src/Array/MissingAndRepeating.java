package Array;

public class MissingAndRepeating {

    public  static  void find(int[] arr){

        int n = arr.length;
        int i =0;


        while (i<n){
            int idx  = arr[i]-1;
            if ((arr[i]-1)==i){
                i++;
            }
            else {
                int temp =  arr[i];
                arr[i] = arr[idx];
                arr[idx] = temp;
            }
        }


    }

    public static void main(String[] args) {
      int  arr[] = {4, 3, 6, 2, 1, 1};
       find(arr);
       for (int ele: arr) System.out.print(ele+" ");
    }
}
