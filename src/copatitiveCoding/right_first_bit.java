package copatitiveCoding;

public class right_first_bit {

    public static void main(String[] args) {

        int decimal = 18;
        int n = binaryToDecimal(decimal);

        String str = Integer.toString(n);
         int position =0;
        for (int i = str.length()-1; i>=0; i--){
            if (str.charAt(i)=='1'){
                ++position;
                System.out.println(position);
                break;
            }
            else ++position;
        }


    }

    private static int binaryToDecimal(int decimal) {
      String str = Integer.toString(decimal);
        int binay=Integer.parseInt(str,10);
        return binay;
    }
}
