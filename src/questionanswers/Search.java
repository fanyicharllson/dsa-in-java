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

//    public static int binarySearch(int[] arr, int target) {
//        int left = 0;
//        int size = arr.length;
//        int right = size;
//        for (int i = 0; i < size; i++) {
//            int min = (left + right) / 2;
//            if (arr[i] == target) {
//                return i;
//            } else if (arr[i] < target) {
//                left = min + 1;
//            } else right = min - 1;
//        }
//        return -1;
//    }

    // Binary search with recursion
    public static int binarySearchRecursion(int[] arr, int target, int left, int right) {
        int size = arr.length;
        int min = (left + right) / 2;
        if (min == target) {
            return min;
        } else if (arr[min] < target) {
            binarySearchRecursion(arr, target, left + 1, right);
        } else {
            binarySearchRecursion(arr, target, left, right - 1);
        }
        return -1;
    }

}
