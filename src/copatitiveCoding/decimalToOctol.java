package copatitiveCoding;

public class decimalToOctol {
    public static void main(String[] args) {

        int n = 55;
         int sum =0;
         int j = 1;
        for (int i =n; i>0; i= i/8){
           sum = sum + (n%8)*j;
           j= j*10;
           n = n/8;
        }

        System.out.println();
        System.out.println(sum);
    }
}
