package copatitiveCoding;

public class countTheSetBits {

    public static int Binary(int n){
         int pw = 1;
         int ans =0;
        while (n>0) {
            int rem = n % 2;
            ans = ans + rem * pw;
            pw = pw * 10;
            n = n/2;
        }
        return ans;
    }

    public  static int   count(int n){
        int num = Binary(n);
        int count =0;
        while (num>0){
          if ((num%10)!=0)count++;
          num= num/10;
        }
        return count;
    }
    public static void main(String[] args) {

        int n = 13;
        System.out.println(Binary(n));
        System.out.println(count(n));

    }
}
