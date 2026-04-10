package sorting;

public class SelectionSort {
    public static void sort() {
        System.out.println("\n\nSelection sort");

        int[] nums = {6, 5, 2, 8, 9, 6};
        int size = nums.length;
        int temp = 0;
        int minIndex = -1;

        System.out.print("Before sorting: \n");
        for (int num : nums) {
            System.out.print(num + " ");
        }

        // sorting algorithm
        for (int i = 0; i < size - 1; i++) {
            minIndex = i;
            for (int j = i + 1; j < size; j++) {
                if (nums[minIndex] > nums[j]) {
                    minIndex = j;
                }
            }
            temp = nums[minIndex];
            nums[minIndex] = nums[i];
            nums[i] = temp;
        }


        System.out.println();
        System.out.print("After sorting: \n");
        for (int num : nums) {
            System.out.print(num + " ");
        }

    }
}
