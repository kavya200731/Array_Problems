
public class CircularSum {

    public static void main(String[] args) {

        int[] arr = {5, -3, 5};

        int total = 0;

        int maxEnding = 0;
        int maxSum = Integer.MIN_VALUE;

        int minEnding = 0;
        int minSum = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            total = total + arr[i];

            // Find maximum subarray sum
            maxEnding = Math.max(arr[i], maxEnding + arr[i]);

            maxSum = Math.max(maxSum, maxEnding);

            // Find minimum subarray sum
            minEnding = Math.min(arr[i], minEnding + arr[i]);

            minSum = Math.min(minSum, minEnding);
        }

        // If all elements are negative
        if (maxSum < 0) {
            System.out.println(maxSum);
        } else {

            int circularSum = total - minSum;

            System.out.println(Math.max(maxSum, circularSum));
        }
    }
}
