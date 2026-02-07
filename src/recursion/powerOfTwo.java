package recursion;

public class powerOfTwo {
    public static void main(String[] args) {

        int n = 32;
        if (pw(n)==n) System.out.println("true");
        else System.out.println("false");
    }

    private static int pw(int n) {
        int p =n;
        if(n==1)return 1;
        return 2*pw(n/2);
    }
}
