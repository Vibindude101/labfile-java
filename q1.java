public class DataTypesAndControlStructures {
    public static void main(String[] args) {
        // Data Types
        int num = 10;
        double price = 20.5;
        char grade = 'A';
        boolean isActive = true;

        // if-else
        if (num > 5) {
            System.out.println("Number is greater than 5");
        } else {
            System.out.println("Number is 5 or less");
        }

        // switch
        switch (grade) {
            case 'A': System.out.println("Excellent"); break;
            case 'B': System.out.println("Good"); break;
            default: System.out.println("Other grade");
        }

        // for loop
        for (int i = 1; i <= 5; i++) {
            System.out.println("For loop value: " + i);
        }

        // while loop
        int n = 1;
        while (n <= 3) {
            System.out.println("While loop value: " + n);
            n++;
        }
    }
}
