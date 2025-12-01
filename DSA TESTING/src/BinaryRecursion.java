public class BinaryRecursion {

    public static int BinarySearch(int[] nums, int target, int start, int end) {
        if (start > end) { // base case
            return -1;
        }

        int mid = start + (end - start) / 2;

        if (nums[mid] == target) {
            return mid; // target found
        } else if (nums[mid] < target) {
            return BinarySearch(nums, target, mid + 1, end); // search right half
        } else {
            return BinarySearch(nums, target, start, mid - 1); // search left half
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int target = 9;

        int result = BinarySearch(nums, target, 0, nums.length - 1);

        if (result == -1) {
            System.out.println("Target not found");
        } else {
            System.out.println("Target found at index " + result);
        }
    }
}
