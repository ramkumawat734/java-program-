package Array;

import java.util.HashMap;

public class minimum_distance_in_array {

    public  static  int minDist(int arr[], int x, int y) {

        HashMap<Integer, Integer> map = new HashMap<>();
         int mn = Integer.MAX_VALUE;

        for (int i =0; i<arr.length;  i++){
            if (arr[i]==x){
              if (map.containsKey(x)){
                  map.put(x,i);
                  if (map.containsKey(y)){
                      int val = map.get(y);
                      int a = Math.abs(i-val);
                      mn = Math.min(mn,a);
                  }
              }
              else {
                  map.put(arr[i],i);
                  if (map.containsKey(y)){
                      int val = map.get(y);
                      int a = Math.abs(i-val);
                      mn = Math.min(mn,a);
                  }
              }

            }
            else if (arr[i]==y) {
                if (map.containsKey(y)){
                        map.put(y,i);
                    if (map.containsKey(x)){
                        int val = map.get(x);
                        int a = Math.abs(i-val);
                        mn = Math.min(mn,a);
                    }

                }
                else  {
                    map.put(arr[i],i);
                    if (map.containsKey(x)){
                        int val = map.get(x);
                        int a = Math.abs(i-val);
                        mn = Math.min(mn,a);
                    }
                }
            }
        }

      if (mn==Integer.MAX_VALUE)return -1;
      return mn;
    }


    public static void main(String[] args) {

        int arr[] =  { 3, 5, 4, 2, 6, 5, 6, 4, 8 };
          int x = 5;
          int y = 4;

        System.out.println(minDist(arr,x,y));

    }
}
