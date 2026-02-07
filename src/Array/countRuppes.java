package Array;

public class countRuppes {
    public static void main(String[] args) {

        //int n = 4800;
//
//        int n1 = 500;
//        int n2 = 200;
//        int n3 = 100;
//        int n4 = 50;
//        int n5 = 20;
//        int n6 = 10;
//        int n7 = 5;
//        int n9 = 2;
//        int n10 = 1;
//
        int num[] ={500,200,100,50,20,10,5,2,1};
        int sum =0, note =0, mod =0;


//        for (int i=0; i<num.length; i++){
//            if (n%num[i]==0){
//                sum = sum+n/num[i];
//                System.out.println(sum);
//                break;
//            }
//            else {
//                  note = n/num[i];
//                  mod = n%num[i];
//                 n = n-(note*num[i]);
//                 sum = sum+note;
//            }
//        }

     int n =4;
         for (int i =1; i<=n;  i++){
             for (int k = 1; k<=(n-i); k++){
                 System.out.print("  ");
             }
             for (int j =1; j<=(2*i-1); j++){
                 System.out.print("*"+" ");
             }
             System.out.println();
         }





    }
}
