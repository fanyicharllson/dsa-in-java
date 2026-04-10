package sorting;

// time complexity of bubbe sort is O(n^2)
public class BubbleSort {

    public static void sort() {
        System.out.println("\n\nBubble sort");

        int[] nums = {6, 5, 2, 8, 9, 6};
        int size = nums.length;
        int temp = 0;

        System.out.print("Before sorting: \n");
        for (int num : nums) {
            System.out.print(num + " ");
        }

        // sorting algorithm
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }

        System.out.println();
        System.out.print("After sorting: \n");
        for (int num : nums) {
            System.out.print(num + " ");
        }

    }
}
