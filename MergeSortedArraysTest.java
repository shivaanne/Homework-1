import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the MergeSortedArrays class.
 */
class MergeSortedArraysTest {

    /**
     * Tests merging two non-empty sorted arrays.
     */
    @Test
    void merge_twoSortedArrays() {
        int[] a = {1, 3, 7};
        int[] b = {2, 2, 5};
        int[] expected = {1, 2, 2, 3, 5, 7};

        // Verifies that the merged array matches the expected sorted order
        assertArrayEquals(expected, MergeSortedArrays.merge(a, b));
    }

    /**
     * Tests merging when the first array is empty.
     */
    @Test
    void merge_oneEmptyArray() {
        int[] a = {};
        int[] b = {1, 2, 3};
        int[] expected = {1, 2, 3};

        // Ensures elements from the non-empty array are copied correctly
        assertArrayEquals(expected, MergeSortedArrays.merge(a, b));
    }

    /**
     * Tests merging when both arrays are empty.
     */
    @Test
    void merge_bothEmptyArrays() {
        int[] a = {};
        int[] b = {};
        int[] expected = {};

        // Confirms that merging two empty arrays returns an empty array
        assertArrayEquals(expected, MergeSortedArrays.merge(a, b));
    }

    /**
     * Tests merging arrays containing negative numbers.
     */
    @Test
    void merge_arraysWithNegativeValues() {
        int[] a = {-5, -2, 0};
        int[] b = {-3, 1, 4};
        int[] expected = {-5, -3, -2, 0, 1, 4};

        // Verifies correct ordering when negative values are present
        assertArrayEquals(expected, MergeSortedArrays.merge(a, b));
    }

    /**
     * Tests that passing null arrays results in an exception.
     */
    @Test
    void merge_nullInput_throwsException() {
        // Verifies that a null first array causes an IllegalArgumentException
        assertThrows(IllegalArgumentException.class,
                () -> MergeSortedArrays.merge(null, new int[]{1}));

        // Verifies that a null second array causes an IllegalArgumentException
        assertThrows(IllegalArgumentException.class,
                () -> MergeSortedArrays.merge(new int[]{1}, null));
    }

    /**
     * Tests that the merged array is sorted in non-decreasing order.
     */
    @Test
    void mergedArray_isSorted() {
        int[] a = {1, 4, 8};
        int[] b = {2, 3, 9};

        // Merges the input arrays
        int[] merged = MergeSortedArrays.merge(a, b);

        // Confirms that the resulting array is sorted
        assertTrue(MergeSortedArrays.isSortedNonDecreasing(merged));
    }
}
