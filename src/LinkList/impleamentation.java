package LinkList;

class sll{
     Node head;
     Node tail;
     int size =0;

   void  addAtTail(int value){

       Node temp =  new Node(value);
       if (head==null)head=tail=temp;
       else {
           tail.Next = temp;
            tail = temp;
       }
       size++;
   }
   void display(){
       Node  temp = head;
       int i =1;
       while (i<=3){
           System.out.print(temp.value+" ");
           temp = temp.Next;
           i++;

       }
       System.out.println();
   }
}

public class impleamentation {
    public static void main(String[] args) {

        sll a = new sll();
          a.addAtTail(10);
          a.addAtTail(20);
          a.addAtTail(30);
          a.addAtTail(40);
          a.addAtTail(50);
          a.addAtTail(45);

          a.display();
       // System.out.println(a.size);

    }
}
