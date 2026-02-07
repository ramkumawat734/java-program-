package Array;

import java.util.ArrayList;
import java.util.Collections;

public class reveseIngroup {

  static   void reverseInGroups(ArrayList<Long> arr,int k) {

      if (k>=arr.size()) {
          long low = 0;
          long high = arr.size()-1;
          while (low < high) {
              long temp = arr.get((int) low);
              arr.set((int) low, arr.get((int) high));
              arr.set((int) high, temp);
              low++;
              high--;
          }
          return;
      }
      long low = 0;
      long high = k-1;
      System.out.println( "low"+arr.get((int) low));
      System.out.println("high"+arr.get((int)high));

      while (low < high) {
          long temp = arr.get((int) low);
          arr.set((int) low, arr.get((int) high));
          arr.set((int) high, temp);
          System.out.println("swaping :"+arr.get((int) low));
          low++;
          high--;
      }
//      System.out.println(arr.get((int) low));
//      System.out.println(arr.get((int) high));


     long l= k;
      long h = arr.size() - 1;
      while (l < h) {
          long temp = arr.get((int) l);
          arr.set((int) l, arr.get((int) h));
          arr.set((int) h, temp);
          l++;
          h--;
      }
  }

    public static void main(String[] args) {

        int[] num = {1, 2 ,3, 4, 5};
        ArrayList<Long> arr = new ArrayList<>();

        for(int i =0; i<num.length; i++){
           arr.add(i, (long) num[i]);
        }


       reverseInGroups(arr,6);

        for(int i =0; i<num.length; i++){
            System.out.print(arr.get(i)+" ");
        }


    }
}
