package String;
public class IPAdress {


    public static boolean isValid(String s) {
        int count =0;
       String str ="";

        for (int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            if (ch!='.'){
                str = str+ch;
            }
            else {
                ++count;
                if (str=="" || (str.length()!=1 && str.charAt(0)=='0'))return  false;
                int x = Integer.parseInt(str);
                if (x>=0 && x<=255 ){
                    str = "";
                }
                else  return false;
            }
        }
         int x   = Integer.parseInt(str);
        if (x>=0 && x<=255 && count==3)return true;
        return false;
    }

    public static void main(String[] args) {
       // ArrayList<Integer> art = new ArrayList<>();
//        String s  ="222.111.111.111";
//        System.out.print(isValid(s));


    }

}
