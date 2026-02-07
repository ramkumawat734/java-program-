package stack;

import java.util.Stack;

public class stackImpleamentUsingLinkList {
    public static void main(String[] args) {

        String str = "(()))";

        Stack<Character> st  = new Stack<>();

        for (int i =0; i<str.length(); i++){
            char ch = str.charAt(i);

            if (ch=='(')st.push(ch);
            else{
                if (st.size()==0){
                    System.out.println(false);
                    break;
                }
                if (st.peek()=='(')st.pop();

            }
        }
        System.out.println((int) '(' +" " +(int)')');
        System.out.println((int) '{' +" " +(int)'}');
        System.out.println((int) '[' +" " +(int)']');

        if (st.isEmpty()) System.out.println("true");
        else System.out.println("false");

    }
}
