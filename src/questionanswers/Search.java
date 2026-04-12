package questionanswers;


public class Search {

    public static void main(String[] args) {
        int[] arr = {2, 5, 7, 10, 14, 18};
        int target = 18;
        int left = 0;
        int size = arr.length;
        int right = size;


        boolean linearResult = lineasearch(arr, target);
        System.out.println("Linear Search: Is " + target + " found: " + linearResult);

//        int binaryResult = binarySearch(arr, target);
//        System.out.println("Binary Search Result(index location): " + binaryResult);

        int binaryResult = binarySearchRecursion(arr, target, left, right);
        System.out.println("Binary Search with Recusion(index location): " + binaryResult);
    }

    public static boolean lineasearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return true;
            }
        }
        return false;
    }

    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int size = arr.length;
        int right = size - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if(arr[mid] == target){
                return arr[mid];
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else right = mid - 1;

        }
        return -1;
    }

    // Binary search with recursion(added this code(trying recursion))
    public static int binarySearchRecursion(int[] arr, int target, int left, int right) {

        if(left > right) return -1;

        int mid = (left + right) / 2;

        if (arr[mid] == target) {
            return mid;
        } else if (arr[mid] < target) {
            return binarySearchRecursion(arr, target, mid + 1, right);
        } else {
            return binarySearchRecursion(arr, target, left, mid - 1);
        }
    }

    // finding first occurance of 7(an attempt)
    public static int firstOccurenceOfSeven(int[] arr, int occuranceValue) {
        int left = 0;
        int size = arr.length;
        int right = size;
        for (int i = 0; i < size; i++) {
            int min = (left + right) / 2;
            if (arr[i] == occuranceValue) {
                return arr[i];
            }
            return i;
        }
        return -1;
    }

}
