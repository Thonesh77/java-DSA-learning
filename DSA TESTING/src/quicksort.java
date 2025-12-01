public class quicksort {

    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        sort(arr, 0, arr.length - 1);

        // print array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    public static void sort(int[] arr, int low, int high) {

        if (low >= high) {
            return;
        }

        int s = low;
        int e = high;
        int m = s + (e - s) / 2;
        int pivot = arr[m];

        while (s <= e) {
            while (arr[s] < pivot) {
                s++;
            }
            while (arr[e] > pivot) {
                e--;
            }
            if (s <= e) {
                int temp = arr[s];
                arr[s] = arr[e];
                arr[e] = temp;
                s++;
                e--;
            }
        }

        // recursive calls , this section lead to full                           y sorted the aray
        if (low < e)
            sort(arr, low, e);

        if (s < high)
            sort(arr, s, high);
    }
}
