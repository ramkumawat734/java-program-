package stack;

import java.util.Stack;

public class paranthisysChecker {
    static boolean isParenthesisBalanced(String s) {

        Stack<Character> st = new Stack<>();

        int n = s.length();

        for (int i =0; i<n; i++){
            if (s.charAt(i)=='{')st.push(s.charAt(i));
            else if (s.charAt(i)=='[')st.push(s.charAt(i));
            else if (s.charAt(i)=='(')st.push(s.charAt(i));

            else {
                 int ch = s.charAt(i);
                 char ch1= st.peek();
                  int p = ch1;
                 if (ch+2==p) System.out.println("equal hai");
                if(st.size()==0)return false;
                if(ch1==(ch+1) || (int)st.peek()==(ch+2)){
                    st.pop();
                }
            }
        }

        System.out.println(st);
        if (st.size()>0)return false;
        return true;

    }
    public static void main(String[] args) {
        System.out.println(isParenthesisBalanced("{([])}"));
        System.out.println("[:"+(int)'[');
        System.out.println("(:"+(int)'(');
        System.out.println("{:"+(int)'{');
        System.out.println("]:"+(int)']');
        System.out.println("):"+(int)')');
        System.out.println("}:"+(int)'}');
    }
}
