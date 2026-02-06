public class MergeSortedArrays {

    /**
     * Merges two sorted arrays into a single sorted array.
     *
     * @param a first sorted array
     * @param b second sorted array
     * @return merged sorted array
     * @throws IllegalArgumentException if either array is null
     */
    public static int[] merge(int[] a, int[] b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Input arrays must not be null.");
        }

        int[] result = new int[a.length + b.length];

        int i = 0; // index for array a
        int j = 0; // index for array b
        int k = 0; // index for result array

        // Merge while both arrays have remaining elements
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                result[k] = a[i];
                i++;
            } else {
                result[k] = b[j];
                j++;
            }
            k++;
        }

        // Copy remaining elements from array a
        while (i < a.length) {
            result[k] = a[i];
            i++;
            k++;
        }

        // Copy remaining elements from array b
        while (j < b.length) {
            result[k] = b[j];
            j++;
            k++;
        }

        return result;
    }

    /**
     * Checks whether an array is sorted in non-decreasing order.
     *
     * @param arr array to check
     * @return true if sorted, false otherwise
     */
    public static boolean isSortedNonDecreasing(int[] arr) {
        if (arr == null) {
            return false;
        }

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }
}
