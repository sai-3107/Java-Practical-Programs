/*
 * Q13. Function Overloading for Swapping
 * Question: Write a program to demonstrate function overloading for swapping two variables of different data types: Integer, Floating Point Number, and Character.
 */

class SwapDemo {
    void swap(int a, int b) {
        System.out.println("Before swap (int): " + a + ", " + b);
        int temp = a; a = b; b = temp;
        System.out.println("After swap (int): " + a + ", " + b);
    }

    void swap(double a, double b) {
        System.out.println("Before swap (double): " + a + ", " + b);
        double temp = a; a = b; b = temp;
        System.out.println("After swap (double): " + a + ", " + b);
    }

    void swap(char a, char b) {
        System.out.println("Before swap (char): " + a + ", " + b);
        char temp = a; a = b; b = temp;
        System.out.println("After swap (char): " + a + ", " + b);
    }

    public static void main(String[] args) {
        SwapDemo s = new SwapDemo();
        s.swap(10, 20);
        s.swap(1.5, 2.5);
        s.swap('A', 'B');
    }
}
