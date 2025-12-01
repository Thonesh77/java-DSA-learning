public class rotatedArray {

    public static int FindTarget(int[] arr, int target, int start, int end) {
        if (start > end) {
            return -1;
        }

        int mid = (start + end) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        // Left half is sorted
        if (arr[start] <= arr[mid]) {
            if (target >= arr[start] && target < arr[mid]) {
                return FindTarget(arr, target, start, mid - 1);
            } else {
                return FindTarget(arr, target, mid + 1, end);
            }
        }

        // Right half is sorted
        if (target > arr[mid] && target <= arr[end]) {
            return FindTarget(arr, target, mid + 1, end);
        } else {
            return FindTarget(arr, target, start, mid - 1);
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        int index = FindTarget(arr, target, 0, arr.length - 1);
        System.out.println("Index of target: " + index);
    }
}
