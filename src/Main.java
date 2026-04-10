import searching.BinarySearch;
import searching.LinearSearch;
import sorting.BubbleSort;
import sorting.SelectionSort;


public class Main {
    public static void main(String[] args) {
        int[] arr = {2, 5, 7, 10, 14, 18};
        int target = 100;

        System.out.println("**********************");
        System.out.println("Linear & Binary Search");
        System.out.println("**********************");

        //linear search
        int linearResult = LinearSearch.search(arr, target);
        System.out.println("Linear Search Index: " + linearResult);

        //Binary search
        int binaryResult = BinarySearch.search(arr, target);
        System.out.println("Linear Search Index: " + binaryResult);

        System.out.println("**********************");
        System.out.println("Bubble, Selection sorts  ...");
        System.out.println("**********************");
        // sorting
        BubbleSort.sort();
        SelectionSort.sort();

    }
}