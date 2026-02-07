package recursion;

public class fact {

    public static void main(String[] args) {
        int n =5;
        System.out.println(recursion(n));

    }

    private static  int  recursion(int n) {
        if (n==1)return 1;
        return n* recursion(n-1);
    }
}
