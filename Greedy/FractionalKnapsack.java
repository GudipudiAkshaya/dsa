import java.util.Arrays;

class Pair implements Comparable<Pair> {

    int wt, value;

    public Pair(int wt, int value) {
        this.wt = wt;
        this.value = value;
    }

    // Sort by value/weight ratio (descending)
    public int compareTo(Pair p) {
        double r1 = (double)this.value / this.wt;
        double r2 = (double)p.value / p.wt;

        return Double.compare(r2, r1);  // descending order
    }
}

public class FractionalKnapsack {

    public static void main(String[] args) {

        Pair arr[] = {
            new Pair(10,60),
            new Pair(40,40),
            new Pair(20,100),
            new Pair(30,120)
        };

        int W = 50;
        double totalvalue = 0;

        Arrays.sort(arr);   // IMPORTANT

        for(int i = 0; i < arr.length; i++) {

            if(W >= arr[i].wt) {
                W -= arr[i].wt;
                totalvalue += arr[i].value;
            }
            else {
                totalvalue += ((double)arr[i].value / arr[i].wt) * W;
                break;
            }
        }

        System.out.println("Maximum value: " + totalvalue);
    }
}

