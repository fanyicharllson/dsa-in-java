package searching;
/* Time complexity is O(log n) cuz if values increases, just one step increses
 *
 * */
public class BinarySearch {
    public static int search(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1; // go to right
            } else {
                right = mid - 1; // go left
            }
        }
        return -1;
    }
}
