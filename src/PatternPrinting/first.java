package PatternPrinting;

import java.util.ArrayList;
import java.util.List;

public class first {
    static List<Integer> list = new ArrayList<>();

    public static List<Integer> pattern(int N) {
        int m = N;
        for (int i = 0; i < Integer.MAX_VALUE; i++) {
            if (N > 0) {
                list.add(N);
                N = N - 5;
            } else {
                for (int j = 0; j < Integer.MAX_VALUE; j++) {
                    if (N == m){
                        list.add(N);
                        return list;
                    }


                    else {
                        list.add(N);
                        N = N + 5;
                    }
                }
            }

        }
        return list;
    }
    public static void main(String[] args) {
      int  n = 16;
        System.out.print(pattern(n));
    }
}
