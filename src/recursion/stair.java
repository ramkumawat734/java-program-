package recursion;

public class stair {
    public  static  int Stair(int n){

        if (n<=2)return n;
        if (n==3)return 4;
        return Stair(n-1)+Stair(n-2)+Stair(n-3);
    }

    public static void main(String[] args) {

         int n = 4;
        System.out.println(Stair(n));

    }
}
