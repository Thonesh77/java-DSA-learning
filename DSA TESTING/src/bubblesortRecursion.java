import java.util.Arrays;

public class bubblesortRecursion {
    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 1};
        bubbleSort(arr, arr.length - 1, 0);
        System.out.println(Arrays.toString(arr));
    }// section part of the array declaration and print area

    static void bubbleSort(int[] arr, int r, int c) {   // taking inputs as a argument
        if (r == 0) {   // row == 0 came out  of the function
            return;
        }

        if (c < r) {  // row 4 now every time the call wil decrese the row - 1, reset the count 0

            // Correct comparison
            if (arr[c] > arr[c + 1]) {   // 0 th value to that position stil the colum + 1 works after words row -2 works the 0 th value is camed to do that
                // swap
                int temp = arr[c];
                arr[c] = arr[c + 1];
                arr[c + 1] = temp;
            }

            bubbleSort(arr, r, c + 1); // increse the colum to traverse full of the array
        } else {
            bubbleSort(arr, r - 1, 0); // next row
        }
    }
}
