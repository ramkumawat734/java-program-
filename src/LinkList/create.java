package LinkList;


  class  imp{
        Node head;
        Node tail;

        void add (int val){
         Node temp = new Node(val);
         if (head==null)head = tail = temp;
         else {
             tail.Next = temp;
             tail = temp;
         }

      }

      void display( ){
          Node temp = head;
          while (temp!=null){
              System.out.print(temp.value+" ");
              temp = temp.Next;
          }
      }

  }



public class create {

//    static Node addTwoLists(Node num1, Node num2) {
//
//        Node temp1 = num1;
//        Node temp2 = num2;
//        int count1 =0;
//        int count2 = 0;
//
//
//        while(temp1!=null){
//            count1 = count1+ temp1.data;
//            temp1 = temp1.next;
//        }
//
//        while(temp2!=null){
//            count2 = count2+temp2.data;
//            temp2 = temp2.next;
//        }
//
//        int sum = count1+ count2;
//
//        Node newHead = new Node (sum%10);
//        newHead.next = null;
//        Node temp = newHead;
//
//        sum = sum/10;
//
//        while(sum>0){
//
//            Node newNode = new Node(sum%10);
//
//            temp.next = newNode;
//            temp = newNode;
//
//            sum = sum/10;
//
//        }
//
//        return temp;
//
//    }


    public static void main(String[] args) {
       imp List = new imp();
       List.add(10);
       List.add(20);
       List.add(30);
       List.add(40);



    }
}
