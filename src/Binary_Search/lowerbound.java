package Binary_Search;

public class lowerbound {
    public static void main(String[] args) {

        int num[] = {3, 4, 5, 1, 2, 3, 8, 9, 12, 13, 14, 15, 16, 17, 18};

        int target = 7;
        int index = -1;
        int low = 1;
        int high = num.length - 2;
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (num[mid] < num[mid - 1] && num[mid] < num[mid + 1]) {
                index = mid;
                break;
            }
            if (num[mid] > num[mid - 1] && num[mid] > num[mid + 1]) {
                index = mid;
                break;
            } else if (num[mid] < num[high]) high = mid - 1;
            else low = mid + 1;
        }


        low = 0;
        high = index;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (num[mid] == target) {
                System.out.println(mid);
                break;
            }
            else if (num[mid]<target)low=mid+1;
            else high = mid-1;
        }

        low = index+1;
        high = num.length-1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (num[mid] == target) {
                System.out.println(mid);
                break;
            }
            else if (num[mid]<target)low=mid+1;
            else high = mid-1;
        }
//        int low =0;
//        int high = num.length-1;
//        int ub =-1;
//        int target = 60;
//        while (low<=high){
//            int mid = low + (high-low)/2;
//            if (num[mid]==target){
//
//                low = mid+1;
//                ub = mid;
//            }
//            else if (num[mid]<target) {
//                low = mid + 1;
//            }
//            else high = mid -1;
//        }
//        System.out.println(ub);
   }
}
