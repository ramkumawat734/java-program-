package basicSortingAlgorithm;

public class problemOnSorting {
    public static void main(String[] args) {

        int num[] = {54,11,28,47,91,63};

        int n = num.length;

        for (int i =0; i<n; i++){
            int count =0;
            int min = Integer.MAX_VALUE;
            for (int j =0; j<n; j++){
                if (num[i]<num[j])count++;
            }
            num[i]=count;
            System.out.println(count);

        }
    }

}
