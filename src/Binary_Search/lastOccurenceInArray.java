package Binary_Search;

public class lastOccurenceInArray {
    public static void main(String[] args) {

        int num[] = {1,2,2,3,3,3,4,4,4,4,5};

         int n = num.length;
         int low = 0;
         int high = n-1;
          int ub = -1;
          int x = 5;
         while (low<=high){

             int mid = low+(high - low)/2;

             if (num[mid]==x) {
                 ub = mid;
                 low = mid + 1;
             }
             else if (num[mid]<x)low= mid+1;
             else high = mid-1;
         }
        System.out.print(ub);
    }
}
