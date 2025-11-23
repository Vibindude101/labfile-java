public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {10, 25, 68, 42, 56};

        // Find largest and second largest
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Second largest does not exist.");
        } else {
            System.out.println("Second largest element: " + second);
        }
    }
}
