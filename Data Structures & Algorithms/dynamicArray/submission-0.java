class DynamicArray {
    private int[] arr;
    private int size;
    private int capacity;

    // Initialize an empty array with the given capacity
    public DynamicArray(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.arr = new int[this.capacity];
    }

    // Return the element at index i
    public int get(int i) {
        return arr[i];
    }

    // Set the element at index i to n
    public void set(int i, int n) {
        arr[i] = n;
    }

    // Push element n to the end of the array
    public void pushback(int n) {
        if (size == capacity) {
            resize();
        }
        arr[size] = n;
        size++;
    }

    // Pop and return the element at the end of the array
    public int popback() {
        size--;
        return arr[size];
    }

    // Double the capacity of the array
    private void resize() {
        capacity *= 2;
        int[] newArr = new int[capacity];
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }
        arr = newArr;
    }

    // Return the number of elements currently in the array
    public int getSize() {
        return size;
    }

    // Return the total capacity of the array
    public int getCapacity() {
        return capacity;
    }
}
