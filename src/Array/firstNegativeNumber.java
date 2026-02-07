package Array;

public class firstNegativeNumber {
    static  int[] FirstNegativeInteger(int arr[], int k) {

        int ans[] = new int[4];
        int i = 0;

        while (i<=arr.length-k){

            for (int j = i; j<(i+k); j++){
                if (arr[j] < 0) {
                    ans[i] = arr[j];
                    break;
                }
            }

            i++;
        }

        return ans;
    }

    public static  void add(int[] arr){
        arr[0] = 10;
    }
    public static void main(String[] args) {
        int a[] = {1,2,3};
        add(a);
        System.out.println(a[0]);
//        int num[] = {-8, 2, 3, -6, 10};
//       int arr[] =   FirstNegativeInteger(num , 2);
//
//       for (int i = 0; i<arr.length; i++){
//           System.out.print(arr[i]+" ");
//       }

    }
}
