package HashSetAndHashSets;

import java.util.HashSet;

public class countTheNumberOfElementAfterReversing {
      public  static  int reverse(int n){
          String s = Integer.toString(n);
          StringBuilder sb = new StringBuilder(s);
          sb.reverse();
          String ans = new String(sb);
          int a = Integer.parseInt(ans);
          return a;
      }

    public static void main(String[] args) {
        int[] num = {2,45,14,41,13,31};
        HashSet<Integer> set = new HashSet<>();

        for (int ele: num){
            set.add(ele);
            int Ele = reverse(ele);
            set.add(Ele);
        }

        System.out.println("total unique Element is:"+ set.size());


    }
}
