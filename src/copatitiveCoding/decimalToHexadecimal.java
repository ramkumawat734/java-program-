package copatitiveCoding;

public class decimalToHexadecimal {
    public  static  char CHAR(int num){
        switch (num){
            case 10: return 'A';
            case 11: return 'B';
            case 13: return 'C';
            case 14: return 'D';
            case 15: return 'E';
        }
        return 'd';
    }
    public static void main(String[] args) {
        int n = 1973;
        char ans[] = new char[100];
        int i = 0;
        while (n > 0) {
            int rem = n % 16;
            if (rem < 10) ans[i++] = (char) (rem + 48);
            else ans[i++] = CHAR(rem);

            n = n / 16;
        }

        for (int j = i-1; j>=0; j--){
            System.out.print(ans[j]);
        }
    }
}
