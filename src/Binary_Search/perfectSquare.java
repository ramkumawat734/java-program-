package Binary_Search;

public class perfectSquare {
    public  static  boolean isPrefectSquare(int n){
        int p =n;
        int low =0;
        int high = n;
        while (low<=high){
            int mid = low+(high - low)/2;

            if ((mid*mid)==p){
                return true;
            }
            else if ((mid*mid)<p)low = mid+1;
            else  high = mid-1;
        }

        return false;
    }

    public static void main(String[] args) {
        System.out.println("ram");
        boolean b = isPrefectSquare(9);
        System.out.println(b);
    }
}
