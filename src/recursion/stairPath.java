package recursion;

public class stairPath {

    public  static  int stair(int n){
        if (n<=2)return 1;
        if (n==3)return 2;
        return stair(n-1)+stair(n-3);

    }
    public static void main(String[] args) {
        System.out.println(stair(5));
    }
}
