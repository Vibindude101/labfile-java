
public class ObjectCounter {
    // Static variable to count instances
    private static int count = 0;

    // Constructor increments count each time
    public ObjectCounter() {
        count++;
    }

    // Static method to get current count
    public static int getCount() {
        return count;
    }

    public static void main(String[] args) {
        ObjectCounter obj1 = new ObjectCounter();
        ObjectCounter obj2 = new ObjectCounter();
        ObjectCounter obj3 = new ObjectCounter();

        System.out.println("Number of objects created: " + ObjectCounter.getCount());
        // You can create more objects and see the count increase.
        ObjectCounter obj4 = new ObjectCounter();
        System.out.println("Number of objects created now: " + ObjectCounter.getCount());
    }
}
