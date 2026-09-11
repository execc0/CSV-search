package org.example.search;

public class ArraySearcher {

    public int upperBound(int[] intArray, int value) {

        int left = 0;
        int right = intArray.length;
        int mid;

        while (left<right) {
            mid = left+(right-left)/2;
            if (intArray[mid] > value) {
                right = mid;
            }
            if (intArray[mid] <= value) {
                left = mid + 1;
            }

        }

        return left;

    }

    public int floor(int[] target, int value) {
        int pos = upperBound(target, value);
        if (pos == 0) {
            return -1;
        }
        return pos - 1;
    }


}
