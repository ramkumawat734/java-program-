package copatitiveCoding;

public class fractionAddition {

    public  static  int gcd(int a, int b){
        if (a==0)return b;
       return gcd(b%a , a);
    }
    public static void main(String[] args) {

        int a = 1, b = 2, c = 3, d = 2;

         int p = a*d+b*c;
         int q = b*d;
         int g = gcd(q,p);
        System.out.println(p/g);
        System.out.println(q/g);

    }
}
