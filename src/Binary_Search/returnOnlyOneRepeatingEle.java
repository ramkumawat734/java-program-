package Binary_Search;

public class returnOnlyOneRepeatingEle {
    public static void main(String[] args) {

     int  arr[] = {1,2,3,4};

     int low =0;
     int high = arr.length-1;
     int ans = -1;
     while (low<=high){

         int mid= low+(high - low)/2;

         if (arr[mid]==mid){
             high = mid-1;
         }
         else low= mid+1;

     }

        System.out.println(low);
    }
}
