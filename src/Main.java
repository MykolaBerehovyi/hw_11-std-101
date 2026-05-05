import mergesort.Merge;
import quicksort.Quick;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Integer[] arr1 = {9, 0, 8, 3, 7, 1, 4};
        System.out.println("Merge Sort initial: " + Arrays.toString(arr1));
        Merge.sort(arr1);
        System.out.println("Merge Sort result: " + Arrays.toString(arr1));

        System.out.println();

        Integer[] arr2 = {5, 4, 2, 9, 1, 7, 3, 8, 6};
        System.out.println("Quick Sort initial: " + Arrays.toString(arr2));
        Quick.sort(arr2);
        System.out.println("Quick Sort result: " + Arrays.toString(arr2));

    }
}