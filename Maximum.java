
import java.util.*;

public class Maximum {

    public static void main(String[] args) {

        int[] arr = {4, 2, 4, 3, 2, 4, 2};

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int i = 0; i < arr.length; i++) {

            if (map.containsKey(arr[i])) {
                map.put(arr[i], map.get(arr[i]) + 1);
            } else {
                map.put(arr[i], 1);
            }
        }

        int maxFreq = 0;
        int answer = Integer.MAX_VALUE;

        // Find maximum frequency
        for (int num : map.keySet()) {

            int freq = map.get(num);

            if (freq > maxFreq) {
                maxFreq = freq;
                answer = num;
            }
            else if (freq == maxFreq && num < answer) {
                answer = num;
            }
        }

        System.out.println(answer);
    }
}
