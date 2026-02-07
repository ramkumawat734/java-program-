package Array;

import java.util.ArrayList;
import java.util.HashMap;

public class findingThreeDigitEvenNumber {


    public static int[] findEvenNumbers(int[] digits) {

        HashMap<Integer,Integer> map = new HashMap<>();



        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i<digits.length; i++){
            if (map.containsKey(digits[i])){
                int value = map.get(digits[i]);
                map.put(digits[i],value+1);
            }
            else {
                map.put(digits[i],1);
            }
        }

        for (int i =100; i<=999; i+=2){
            int x = i;
            int c = x%10; x= x/10;
            int b = x%10; x= x/10;
            int a = x;

            if (map.containsKey(a)){
                int aFreq = map.get(a);

                map.put(a,aFreq-1);

                 if (aFreq==1)map.remove(a);

                 if (map.containsKey(b)){
                    int bFreq = map.get(b);
                    map.put(b,bFreq-1);
                    if (bFreq==1)map.remove(b);
                    if (map.containsKey(c)){
                        list.add(i);
                    }
                    map.put(b,bFreq);
                }

                map.put(a,aFreq);
            }
        }
        int ans[] = new int[list.size()];

        for (int i =0; i<ans.length; i++){
            ans[i] = list.get(i);
        }
      return ans;
    }

    public static void main(String[] args) {

      int [] arr= {1,2,2,4};

      int ans[] = findEvenNumbers(arr);
      for (int ele: ans) System.out.print(ele+" ");

    }
}
