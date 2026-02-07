package Binary_Search;

public class lower_bound_Upper_Bound {
    public static void main(String[] args) {

        int num[] = {10,20,30,30,30,40,50,60,70};

        int low = 0;
        int high = num.length-1;
        int tar = 30;
        int lb =-1;
        while (low<=high){

            int mid = low+(high - low)/2;

            if (num[mid]==tar){
                lb = mid;
              low= mid+1;
            }
            else if (num[mid]<tar){
                low  = mid+1;
            }
            else
                high= mid-1;
        }
        System.out.println(lb);


    }
}
