package recursion;

public class OneToN {

    public static void main(String[] args) {

     int n = 5;
        num(n);

    }

    private static void   num(int n) {

        if (n==0) return ;

        num(n - 1);
        System.out.println(n);
    }
}
