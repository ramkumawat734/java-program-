package TwoDArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class paskal_tringle {
//    public  static  int Sum(){
//
//    }
    public static  List<List<Integer>>  generate(int n){
        List<List<Integer>> arr = new ArrayList<>(n);

          for(int i =0; i<n; i++)
          {
              List<Integer> l = new ArrayList<>();
              for (int j =0; j<=i; j++){
                  if (j==0|| j==i)l.add(1);
                  else l.add(arr.get(i-1).get(j)+arr.get(i-1).get(j-1));
              }
              arr.add(l);
          }




return arr;

    }
    public static void main(String[] args) {
        int n = 4;
        List<List<Integer>> l = generate(5);

        for (int i =0; i<l.size(); i++){
            for (int j =0; j<l.get(i).size(); j++){
                System.out.print(l.get(i).get(j)+" ");
            }
            System.out.println();
        }
    }
}
