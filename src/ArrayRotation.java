import java.util.Arrays;

public class ArrayRotation {

    // rotate array LEFT by d position
    public static void rotate(int[] arr, int d) {
        int n = arr.length;

        if (n == 0) {
            System.out.println("Array is empty. No rotation can be done.");
            return;
        }

        d = d % n; // handle d > n

        System.out.println("Rotating array LEFT by " + d + " positions.");

        if (d == 0) {
            System.out.println("d is 0. Array stays the same.");
            return;
        }

        int[] temp = new int[d];

        // store first d elements
        for (int i = 0; i < d; i++) temp[i] = arr[i];

        // shift remaining elements
        for (int i = d; i < n; i++) arr[i - d] = arr[i];

        // copy temp to the end
        for (int i = 0; i < d; i++) arr[n - d + i] = temp[i];
    }
}

class ArrayRotationDemo {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};

        System.out.println("Original array: " + Arrays.toString(arr));
        ArrayRotation.rotate(arr, 2);
        System.out.println("Rotated array : " + Arrays.toString(arr));

        System.out.println();

        int[] arr2 = {10,20,30,40,50,60};
        System.out.println("Original array: " + Arrays.toString(arr2));
        ArrayRotation.rotate(arr2, 8);
        System.out.println("Rotated array : " + Arrays.toString(arr2));
    }
}
