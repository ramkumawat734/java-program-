package Array;

public class maximumSubArraywithSumZero {



    public  static  int powerNum(int a, int b){

        if (b==1)return a;

        if (b%2==0){
            int ans = powerNum(a,b/2);
            return ans*ans;
        }
        else {
            int ans = powerNum(a,b/2);
            return a*ans*ans;
        }


    }



    public static void main(String[] args) {

        System.out.println(powerNum(2,7));


    }
}