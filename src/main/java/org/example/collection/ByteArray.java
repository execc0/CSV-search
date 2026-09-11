package org.example.collection;

public class ByteArray {

    private static final int DEFAULT_CAPACITY = 16;
    private static final double GROWTH_FACTOR = 1.5;

    private byte [] data;
    private int size = 0;


    public ByteArray(int initialCapacity) {

        if (initialCapacity < 0) throw new RuntimeException("The capacity of an array must be a positive number");
        this.data = new byte[initialCapacity];

    }

    public ByteArray() {
        this.data = new byte[DEFAULT_CAPACITY];
    }

    public void add(byte value) {
        checkSize(size+1);
        this.data[size] = value;
        size++;

    }

    public void set(byte value, int index) {
        this.data[index] = value;
    }

    public byte get(int index) {
        return this.data[index];
    }

    public int size() {
        return this.size;
    }

    public byte[] toArray() {
        byte[] newArray = new byte[size];
        System.arraycopy(data, 0, newArray, 0, size);
        return newArray;
    }

    private void checkSize(int newSize) {
        if (newSize > data.length) {
            expand();
        }
    }

    private void expand() {
        byte[] newArray = new byte[(int) (size*GROWTH_FACTOR)];
        System.arraycopy(data, 0, newArray, 0, this.size);
        data = newArray;
    }


}
