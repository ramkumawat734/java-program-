package String;

public class StringToInteger {
     public  static  int Convert(char ch){
         switch (ch){
             case 'I': return 1;
             case 'V': return  5;
             case 'X': return 10;
             case 'L': return 50;
             case 'C': return  100;
             case 'D': return 500;
             case 'M': return  1000;
         }
         return -1;
     }
    public  static  int romanToDecimal(String str) {
         if (str.length()==1)return Convert(str.charAt(0));
       int  sum =0;
       for(int i =0; i<str.length()-1; i++){
           if (Convert(str.charAt(i))>=Convert(str.charAt(i+1))){
               sum = sum + Convert(str.charAt(i));
           }
           else {
               sum = sum - Convert(str.charAt(i));
           }
       }
       return sum+Convert(str.charAt(str.length()-1));
    }
    public static void main(String[] args) {
        String s =  "I";
        System.out.println(romanToDecimal(s));
        int[] num={1,2,4,5};

    }
}
