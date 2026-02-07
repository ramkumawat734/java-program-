package Array;

public class kthSmallestEle {

    public static int kthSmallest(int[] arr, int k) {

        int n = arr.length;

        int mx = Integer.MIN_VALUE;

        for (int ele:arr){
            if (ele>mx) mx= ele;
        }
//        System.out.println(mx);

        int ansArr[] =  new int[n+mx];

        for (int i =0; i<n; i++){
            ansArr[(arr[i]-1)] = arr[i];
        }

        mx = Integer.MIN_VALUE;

        for (int i =0; i<ansArr.length; i++){
            if (k==0)return mx;
            if (ansArr[i]!=0 && ansArr[i]>mx){
//                System.out.print(ansArr[i]+"  ");
                mx = ansArr[i];
                k--;
            }
        }


     return mx;
    }

    public static void main(String[] args) {

        int arr [] = {7, 10, 4, 3, 20, 15};

        System.out.println(kthSmallest(arr, 3));
    }
}
