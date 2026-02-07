package HashMap;

import java.util.HashMap;
import java.util.HashSet;

public class equalsArray {
    public static boolean checkEqual(int[] a, int[] b) {

        if (a.length!=b.length)return false;

        HashMap<Integer,Integer> set1 = new HashMap<>();
        HashMap<Integer,Integer> set2 = new HashMap<>();

        for (int i=0; i<a.length; i++){
            set1.put(i,a[i]);
        }
        for (int i=0; i<b.length; i++){
            set2.put(i,b[i]);
        }

        for (int ele: set1.values()){
 
            if (set1.size()==0 && set2.size()==0)break;
            if (set1.containsValue(ele)) {
                set1.remove(ele);
                set2.remove(ele);
                System.out.print(ele + " ");
            }
            else break;
        }
        System.out.println(set2);
        return false;
    }
    public static void main(String[] args) {

       int  a[] = {1, 2, 5, 7, 0};
       int  b[] = {2, 7, 5, 0, 1};

        System.out.println(checkEqual(a,b));

    }
}
