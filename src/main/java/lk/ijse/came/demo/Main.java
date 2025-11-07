package lk.ijse.came.demo;
import java.util.Arrays;


public class Main {
    static void main() {

        var nums1 = new int[]{12, -8, 4, 0, 19, 7, -3, 7, 2, -10, 5, 5, 14, 0, -1, 9, 3, -6, 8, 11};
        var nums2 = new int[]{0, 0, -1, -1, -3, 0, 2};
        var nums3 = new int[]{10, 7, 5, 3, 1, 0, -1};
        var nums4 = new int[]{-4, -1, 0, 2, 6, 9};

        int[][] inputs = new int[][]{nums1, nums2, nums3, nums4};


        for (int i = 0; i < inputs.length; i++) {
            System.out.println("Start: " + Arrays.toString(inputs[i]));
            mergeSort(inputs[i]);
            System.out.println("End: " + Arrays.toString(inputs[i]) + "\n");
        }

    }

    private static void mergeSort(int[] inputArray) {
        if (inputArray.length <= 1) {
            return;
        }

        int midIndex = inputArray.length / 2;
        int[] left = new int[midIndex];
        int[] right = new int[inputArray.length - midIndex];

        for (int i = 0; i < midIndex; i++) {
            left[i] = inputArray[i];
        }

        for (int i = midIndex; i < inputArray.length; i++) {
            right[i-midIndex] = inputArray[i];
        }


        mergeSort(left);
        mergeSort(right);

        merge(inputArray, left, right);

    }

    private static void merge(int[] inputArray, int[] left, int[] right) {

        int leftSize = left.length;
        int rightSize = right.length;

        int i = 0, j = 0, k = 0;

        while (i < leftSize && j < rightSize) {
            if (left[i] <= right[j]) {
                inputArray[k] = left[i];
                i++;
            } else {
                inputArray[k] = right[j];
                j++;
            }
            k++;
        }

        while (i < leftSize) {
            inputArray[k] = left[i];
            i++;
            k++;
        }

        while (j < rightSize) {
            inputArray[k] = right[j];
            j++;
            k++;
        }

    }
}
