interface Printable {
    void print();
}

interface Showable {
    void show();
}

public class DemoInterfaces implements Printable, Showable {
    public void print() {
        System.out.println("Printing from Printable interface");
    }
    public void show() {
        System.out.println("Showing from Showable interface");
    }
    public static void main(String[] args) {
        DemoInterfaces obj = new DemoInterfaces();
        obj.print();
        obj.show();
    }
}
