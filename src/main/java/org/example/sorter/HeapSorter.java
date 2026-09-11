package org.example.sorter;

import org.example.comparator.Comparator;

public class HeapSorter implements Sorter {

    public void sort(int[] array, Comparator comparator) {

        int n = array.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(array, i, n, comparator);
        }
        for (int end = n - 1; end > 0; end--) {
            swap(array, 0, end);
            siftDown(array, 0, end, comparator);
        }

    }

    private void siftDown(int[] array, int start, int heapSize, Comparator comparator) {
        int root = start;

        while (true) {
            int left = 2 * root + 1;
            int right = 2 * root + 2;
            int largest = root;

            if (left < heapSize && comparator.compare(array[left], array[largest]) > 0) {
                largest = left;
            }
            if (right < heapSize && comparator.compare(array[right], array[largest]) > 0) {
                largest = right;
            }
            if (largest == root) {
                break;
            }

            swap(array, root, largest);
            root = largest;
        }
    }

    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

}
