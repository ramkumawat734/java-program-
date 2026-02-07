package stack;



public class stackImpleamentUsingArray {

  public  static   class Stack{

        private  int[] num = new int[100];
        int idx =0;

        void push(int x){
           num[idx]=x;
           idx++;
        }

        int peek(){
            if (idx==0){
                System.out.println("stack is empty!");
                return -1;
            }
            return num[idx-1];
        }

        int pop(){
            if (idx==0){
                System.out.println("stack is empty!");
                return -1;
            }
            int top = num[idx-1];
            num[idx-1]=0;
            idx--;
            return top;
        }

        void display(){
            for (int i =0; i<idx; i++){
                System.out.print(num[i]+" ");
            }
            System.out.println();
        }

        int size(){
            return idx;
        }
    }
    public static void main(String[] args) {

        Stack st = new Stack();
         st.push(5);//5
         st.push(4);// 5 4
         st.push(3);//5 4 3
         st.push(2);//5 4 3 2

        System.out.println(st.pop());
        st.display();


    }
}
