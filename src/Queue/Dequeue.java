package Queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class Dequeue {

    public  static  String BTD(int n){
        StringBuilder sb = new StringBuilder();
        while (n>1){
            int rem = n%2;
            sb.append(rem);
            n = n/2;
        }
        sb.append(1);
        return sb.reverse().toString();
    }

    public static void main(String[] args) {


        int n = 7;
        System.out.println(BTD(n));

//        Deque<Integer> dq = new ArrayDeque<>();
//        dq.add(10);
//        System.out.println(dq);
//        dq.addFirst(10);
//        dq.addLast(90);
//        System.out.println(dq);
//        System.out.println(dq.remove());
    }
}
