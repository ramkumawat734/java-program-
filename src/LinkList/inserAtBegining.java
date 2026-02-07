package LinkList;

import java.util.LinkedList;
import java.util.List;

class InserStarting{
       Node head;
       Node tail;

       void addEnd(int value){
           Node temp = new Node(value);
           if (head == null)head = tail = temp;
           else {
               tail.Next= temp;
               tail = temp;
           }
       }

       void  addStart(int value){
           Node temp = new Node(value);
           if (head==null)head=tail=temp;
           else {
               temp.Next=head;
               head =temp;
           }
       }
       void  change(int i, int ele) {
       }
    public static void main(String[] args) {
        InserStarting arr = new InserStarting();
        arr.addEnd(10);
        arr.addEnd(20);
        arr.addEnd(30);
        arr.addEnd(50);
        arr.addEnd(60);












    }
}
