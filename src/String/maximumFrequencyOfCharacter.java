package String;

public class maximumFrequencyOfCharacter {
    public static char getMaxOccuringChar(String str) {

        int num[] = new int[26];

        for (int i =0; i<str.length(); i++){
            char ch = str.charAt(i);
            num[ch-'a']++;
        }
        int max = Integer.MIN_VALUE;
        int index = -1;
        for (int i =0; i<num.length; i++){
            if (num[i]>max) {
                max = num[i];
                index = i;
                 }
            }

        int c = 'a'+index;
        return (char) c;
    }
    public static void main(String[] args) {
        String s = "ramkumawat";
        System.out.println(getMaxOccuringChar(s));
    }
}
