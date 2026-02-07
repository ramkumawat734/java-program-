package series;

public class SquaresDifference {

     public  static long squaresDiff(int N){
      long sum1 = 0;
      long sum2 =0;
       for (int i = 1; i<=N; i++){
           sum2= sum2+ i;
           sum1 =sum1+ ((long) i *i);
       }

      return Math.abs((sum2*sum2)-sum1);
    }

    public static void main(String[] args) {
        int n = 2;
        System.out.println(squaresDiff(n));
    }
}
