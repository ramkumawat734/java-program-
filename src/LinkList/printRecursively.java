package LinkList;

public class printRecursively {
      public  static  void  recurive(Node a){

          Node temp = a;
          if (temp==null)return;
          System.out.println(temp.value);
          recurive(temp.Next);


      }

    public static void main(String[] args) {

         Node a = new Node(10);
         Node b = new Node(20);
         Node c = new Node(30);
         Node d = new Node(40);
         Node e = new Node(50);
         Node f = new Node(60);

         a.Next = b;
         b.Next = c;
         c.Next = d;
         d.Next = e;
         e.Next = f;


         recurive(a);

    }
}
