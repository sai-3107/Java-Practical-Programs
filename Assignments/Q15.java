/*
 * Q15. Distance in Centimeters
 * Question: Create a class Distance with variables feet and inches, methods getValue(), showDistance(), centi() to convert distance into centimeters, and display() to display the result. It should also have a constructor. Create two objects and display their values in centimeters.
 */

class Distance {
    int feet;
    int inches;

    Distance(int feet, int inches) {
        this.feet = feet;
        this.inches = inches;
    }

    void getValue(int feet, int inches) {
        this.feet = feet;
        this.inches = inches;
    }

    void showDistance() {
        System.out.println(feet + " feet " + inches + " inches");
    }

    double centi() {
        return (feet * 12 + inches) * 2.54;
    }

    void display() {
        showDistance();
        System.out.println("Centimeters = " + centi());
    }

    public static void main(String[] args) {
        Distance d1 = new Distance(5, 6);
        Distance d2 = new Distance(3, 4);

        d1.display();
        d2.display();
    }
}
