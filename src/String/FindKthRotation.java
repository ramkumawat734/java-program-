package String;

public class FindKthRotation {
    public  static int findKRotation(int[] arr) {

         int low = 1;
         int high = arr.length-2;

         while (low<=high){
             int mid = low+(high - low)/2;

             if (arr[mid]<arr[mid-1] && (arr[mid]<arr[mid+1]))return mid;
             else if (arr[mid]<arr[high])high= mid-1;
             else low = mid+1;
         }
         return 0;
    }
    public static void main(String[] args) {
      int num[] = {7,8,9,10,1, 2, 3, 4,};
        System.out.println(findKRotation(num));


    }
}
