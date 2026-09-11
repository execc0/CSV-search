package org.example.collection;

public class IntArray {

    private static final int DEFAULT_CAPACITY = 16;
    private static final double GROWTH_FACTOR = 1.5;

    private int [] data;
    private int size = 0;

    public IntArray(int initialCapacity) {

        if (initialCapacity < 1) throw new RuntimeException("The capacity of an array must be a positive number");
        this.data = new int[initialCapacity];

    }

    public IntArray() {
        this.data = new int[DEFAULT_CAPACITY];
    }

    public void add(int value) {
        checkSize(size+1);
        this.data[size] = value;
        size++;

    }

    public void set(int value, int index) {
        this.data[index] = value;
    }

    public int get(int index) {
        return this.data[index];
    }

    public int size() {
        return this.size;
    }

    public int[] toArray() {
        int[] newArray = new int[size];
        System.arraycopy(data, 0, newArray, 0, size);
        return newArray;
    }

    private void checkSize(int newSize) {
        if (newSize > data.length) {
            expand();
        }
    }

    private void expand() {
        int[] newArray = new int[(int) (size*GROWTH_FACTOR)];
        System.arraycopy(data, 0, newArray, 0, this.size);
        data = newArray;
    }


}
