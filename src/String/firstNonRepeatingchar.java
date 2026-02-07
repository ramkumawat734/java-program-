package String;

import java.util.Arrays;

public class firstNonRepeatingchar {
    static char nonrepeatingCharacter(String s) {
        char[]num = s.toCharArray();
        Arrays.sort(num);

        return 'a';
    }
    public static void main(String[] args) {

        String s = "hello";
        System.out.println(nonrepeatingCharacter(s));
    }
}
