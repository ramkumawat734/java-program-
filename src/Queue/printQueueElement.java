package Queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class printQueueElement {
    public static void main(String[] args) {

        Queue<Integer> q = new ArrayDeque<>();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        System.out.println(q);

        Queue<Integer> newQ = new ArrayDeque<>();

        while (q.size()>0){
            newQ.add(q.remove());
        }

        while (newQ.size()>0){
            System.out.print(newQ.element()+" ");
            q.add(newQ.remove());
        }
    }
}
