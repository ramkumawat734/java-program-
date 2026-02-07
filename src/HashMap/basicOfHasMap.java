package HashMap;

import java.util.HashMap;

public class basicOfHasMap {
    public static void main(String[] args) {

        HashMap<String , Integer>   map = new HashMap<>();
        map.put("ram",99);
        map.put("shyam", 66);
        map.put("karan",99);
//        System.out.println(map);
//        System.out.println(map.containsValue(99));

//        for (String key: map.keySet()){
//            System.out.print(key+" ");
//        }
//
//         for(int val : map.values()){
//             System.out.print(val+" ");
//         }

        for (String key: map.keySet()){
            System.out.println(key+" :"+map.get(key));
        }
    }
}

