package Array;

public class Segregate0sand1s {
   public static void segregate0and1(int[] arr) {

      int n = arr.length;
      int low = 0;
      int high = n-1;

      while (low<=high){
          if (arr[low]==0 && arr[high]==0) low++;
          else if (arr[low]==0 && arr[high]==1)low++;
          else  if (arr[low]==1 && arr[high]==0){
              int temp = arr[low];
              arr[low] = arr[high];
              arr[high] = temp;
              low++;
              high--;
          }
          else  high --;
      }
    }
    public static void main(String[] args) {
      int  arr[] = {0, 0, 1, 1, 0,0,0,0,1,1,1,0,0,0};
      for (int ele: arr) System.out.print(ele+" ");
        System.out.println();
      segregate0and1(arr);
        for (int ele: arr) System.out.print(ele+" ");

    }
}
