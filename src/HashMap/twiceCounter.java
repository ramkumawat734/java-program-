package HashMap;

import java.util.HashMap;

public class twiceCounter {

    public  static int countWords(String list[])
    {

        HashMap<String , Integer> map = new HashMap<>();

        for(int i =0; i<list.length; i++){
            String s = list[i];
            if(map.containsKey(s)){
                int val = map.get(s)+1;
                map.put(s, val);
            }
            else {
                map.put(s,1);
            }
        }
        int count =1;
         for (String key : map.keySet()){
             int val = map.get(key);
             if (val>1)count++;
         }
       return count;
    }


    public static void main(String[] args) {
       String[] list = {"Geeks", "For", "Geeks"};
        System.out.println(countWords(list));
    }
}
