import java.util.Comparator;
import java.util.Arrays;

class Active {
    int first, second;

    Active(int a, int b) {
        this.first = a;
        this.second = b;
    }
}

class Mycmp implements Comparator<Active> {
    public int compare(Active a1, Active a2) {
        return Integer.compare(a1.second, a2.second);
    }
}

public class ActivitySel{

    public static void main(String[] args) {

        Active[] arr = {
            new Active(1,3),
            new Active(2,4),
            new Active(3,8),
            new Active(10,11)
        };

        Arrays.sort(arr, new Mycmp());

        int res = 1;
        int prev = 0;

        for(int curr = 1; curr < arr.length; curr++){
            if(arr[curr].first >= arr[prev].second){
                res++;
                prev = curr;
            }
        }

        System.out.println("Maximum activities: " + res);
    }
}
