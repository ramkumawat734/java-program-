package HashSetAndHashSets;

import java.util.HashSet;

public class FindMaximumNumberofStringPairs {
//    public static int maximumNumberOfStringPairs(String[] words) {
  //      HashSet<String> str = new HashSet<>();
//
//
//
//    }
    public static void main(String[] args) {
        String[] words = {"cd","ac","dc","ca","zz"};
        int count =0;
        HashSet<String> str = new HashSet<>();

        for (int i =0; i<words.length; i++){
            String rev = reverse(words[i]);

            if (str.contains(rev)){
                count++;
            }
            else {
                str.add(words[i]);
            }
        }
        System.out.println(count);
    }

    private static String reverse(String word) {
        StringBuilder sb = new StringBuilder(word);
        return sb.reverse().toString();
    }
}
