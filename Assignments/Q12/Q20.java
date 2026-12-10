/*
 * Q20. Generic findMaximum()
 * Question: Design a generic method findMaximum() that accepts an array of comparable elements and returns the maximum element. Demonstrate the method with integers, floating-point numbers, and strings.
 */

class GenericMaximum {
    public static <T extends Comparable<T>> T findMaximum(T[] arr) {
        T max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(max) > 0) {
                max = arr[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Integer[] numbers = {10, 50, 20, 40};
        Double[] decimals = {2.5, 8.7, 3.2};
        String[] words = {"Apple", "Mango", "Banana"};

        System.out.println("Maximum integer = " + findMaximum(numbers));
        System.out.println("Maximum double = " + findMaximum(decimals));
        System.out.println("Maximum string = " + findMaximum(words));
    }
}
