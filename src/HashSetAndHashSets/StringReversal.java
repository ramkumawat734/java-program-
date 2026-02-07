package HashSetAndHashSets;

import java.util.HashSet;

public class StringReversal
{
    public  static  String reverseString(String s)
    {
        HashSet<Character> set = new HashSet<>();

         for (int i =0; i<s.length(); i++){

             if (s.charAt(i)!=' '){
                 set.add(s.charAt(i));
             }
         }
        StringBuilder sb = new StringBuilder();
          for (int i = s.length()-1; i>=0; i--){
              if (set.contains(s.charAt(i))){
                  sb.append(s.charAt(i));
                  set.remove(s.charAt(i));
              }
          }
        return  sb.toString();
    }
    public static void main(String[] args) {
        String  s ="geeks for geeks";
        System.out.println(reverseString(s));

    }
}
