package SlidingWindow;
import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class first_negative_number_of_sized_k_wimdow {

    static ArrayList<Integer> firstNegInt(int arr[], int k) {

        ArrayList<Integer> ansList = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();


        int i =0;
        int j =0;
        int n = arr.length;

        while (j<n){

          if (arr[j]<0){
              queue.add(arr[j]);
          }

            if (j - i + 1 == k) {


                if (queue.isEmpty()){
                    ansList.add(0);
                }
                else {
                    int x = queue.peek();
                    ansList.add(x);
                    if (arr[i] < 0) queue.remove();
                }

                i++;
                j++;

          }
            else  j++;
        }

        System.out.println(ansList);
        return ansList;
    }

    public static void main(String[] args) {

        int arr[] = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;

        firstNegInt(arr,k);
    }
}
