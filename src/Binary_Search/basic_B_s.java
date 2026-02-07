package Binary_Search;

public class basic_B_s {
    public static void main(String[] args) {


        int n = 121;
        String s = Integer.toString(n);
        StringBuilder sb  = new StringBuilder(s);

        String p  = new String(sb.reverse());
        if (p.equals(s)) System.out.println(true);
        else System.out.println(false);



//        int num[] ={12,14,66,78,88,99};
//
//        int low =0;
//        int high = num.length-1;
//        int target = 1;
//        boolean flag = false;
//        while (low<=high){
//            int mid = low+ (high-low)/2;
//
//            if (num[mid]==target){
//               flag = true;
//                break;
//            }
//            else if (num[mid]>target){
//                high= mid-1;
//            }
//            else low= mid+1;
//        }
//        System.out.println(flag);
    }
}
