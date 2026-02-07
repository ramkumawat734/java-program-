package LinkList;

import java.util.LinkedList;
import java.util.List;

 public class AddTwoNumbers {


   public static class meriKhudKiLinkLIst{

        Node head;
        Node tail;

       void  add(int value){
           Node temp = new Node(value);
           if (head==null){
               head = temp;
               tail = temp;
           }
           else {
               tail.Next = temp;
               tail = temp;
           }
       }
    }



     public static Node addTwoNumbers(Node l1Head, Node l2Head) {


         // li-> 2-> 4 -> 3

         // l2 -> 5 ->6 -> 4
          int carry =0;
         Node i =l1Head;
         Node  j = l2Head;

         Node ansNode = new Node(0);

         Node temp = ansNode;

         while (i!=null && j!=null){

             int x = i.value+j.value+carry;

             if (x<=9){
                 Node newNode = new Node(x);
                 temp.Next = newNode;
                 temp = temp.Next;
                 carry =0;
                 i=i.Next;
                 j = j.Next;
             }
             else {
                 int y = x%10;
                 Node newNode = new Node(y);
                 temp.Next = newNode;
                 temp =temp.Next;
                 i=i.Next;
                 j = j.Next;
                 carry = 1;
             }

         }

         System.out.println("carry:"+carry);

         while (i!=null){

             int x = i.value+carry;

             if (x<=9){
                 Node newNode = new Node(x);
                 temp.Next = newNode;
                 temp = temp.Next;
                 carry =0;
                 i=i.Next;

             }
             else {
                 int y = x%10;
                 Node newNode = new Node(y);
                 temp.Next = newNode;
                 temp =temp.Next;
                 i=i.Next;
                 carry = 1;
             }

         }

         while (j!=null){


             int x = j.value+carry;

             if (x<=9){
                 Node newNode = new Node(x);
                 temp.Next = newNode;
                 temp = temp.Next;
                 carry =0;
                 i=i.Next;

             }
             else {
                 int y = x%10;
                 Node newNode = new Node(y);
                 temp.Next = newNode;
                 temp =temp.Next;
                 i=i.Next;
                 carry = 1;
             }

         }

         if (carry==1){
             Node newNode = new Node(1);
             temp.Next=newNode;
         }

         return  ansNode.Next;
     }

    public static void main(String[] args) {

        meriKhudKiLinkLIst ll1 = new  meriKhudKiLinkLIst();

        ll1.add(9);
        ll1.add(9);
         ll1.add(9);
         ll1.add(9);
         ll1.add(9);
         ll1.add(9);
         ll1.add(9);



         meriKhudKiLinkLIst ll2 = new meriKhudKiLinkLIst();

         ll2.add(9);
         ll2.add(9);
         ll2.add(9);
         ll2.add(9);




         Node head = addTwoNumbers(ll1.head, ll2.head);

         Node temp = head;

         while (temp!=null){
             System.out.print(temp.value+" ");
             temp = temp.Next;
         }




    }
}
