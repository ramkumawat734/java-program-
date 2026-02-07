package LinkList;

 class DLL{
     dNode head;
     dNode tail;
     public void display(dNode node){
         dNode temp = node;
         while (temp!=null){
             System.out.print(temp.data+" ");
             temp= temp.Next;
         }
         System.out.println();
     }
     public  void  insert(int val){
         dNode temp = new dNode(val);
         if(head==null)head=tail=temp;
         else {
             tail.Next = temp;
             temp.prev = tail;
             tail = temp;
         }
     }
     public  void insertAtHead(int val){
         dNode t = new dNode(val);
         t.Next = head;
         head.prev = t;
         head = t;
     }
 }
public class doublyLinkList{
    public  static  void print(dNode tail){
        dNode temp = tail;
        while (temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.prev;
        }
        System.out.println();
    }
    public static void main(String[] args) {

      DLL a = new DLL();
        a.insert(10);
        a.insert(20);
        a.insert(30);
        a.insert(40);

        a.display(a.head);
        a.insertAtHead(99);
        a.display(a.head);



//      dNode a = new dNode(10);
//      dNode b = new dNode(20);
//      dNode c = new dNode(30);
//      dNode d = new dNode(40);
//      dNode e = new dNode(50);
//
//      a.Next = b; b.prev = a;
//      b.Next = c; c.prev = b;
//      c.Next = d; d.prev = c;
//      d.Next = e; e.prev = d;

//      print(d);
    }
}
