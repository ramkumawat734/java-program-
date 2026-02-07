package recursion;

import java.util.ArrayList;

public class josephusProblem {


    public  static  int  lastPersonPostion(ArrayList<Integer> list,int k, int index, int ans){

        if (list.size()==1){
            ans =list.get(0);
            return ans;
        }


        int idx = (index+k)%list.size();
        list.remove(idx);
        System.out.println(list);

       return lastPersonPostion(list,k,idx,ans);
    }


    public static int josephus(int n, int k) {

        ArrayList<Integer> list = new ArrayList<>();

        for (int i =1; i<=n; i++)list.add(i);

        System.out.println(lastPersonPostion(list,k-1,0,-1));


        return -1;
    }


    public static void main(String[] args) {

        int []arr = {1,2,2,4,6,6};


    }
}
