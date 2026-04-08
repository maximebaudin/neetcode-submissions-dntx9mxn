class DynamicArray {

    private int[] dynamicArray;
    private int size;
    private int capacity;

    public DynamicArray(int capacity) {
        this.dynamicArray  = new int[capacity];
        this.size = 0;
        this.capacity = capacity;
    }

    public int get(int i) {
        return this.dynamicArray[i];
    }

    public void set(int i, int n) {
       this.dynamicArray[i] = n;
    }

    public void pushback(int n) {
        if(this.size == this.capacity){
            this.resize();
        }
        this.dynamicArray[this.size] = n; 
        this.size = this.size + 1;
    }

    public int popback() {
        this.size = this.size - 1;
        return this.dynamicArray[this.size];
    }

    private void resize() {
        int newCapacity = this.getCapacity() * 2;
        this.capacity = newCapacity;
        int[] newDynamicArray  = new int[newCapacity];
        for(int i = 0 ; i < this.dynamicArray.length ; i++) {
            newDynamicArray[i] = this.dynamicArray[i];
        }
        this.dynamicArray = newDynamicArray;
    }

    public int getSize() {
        return this.size;
    }

    public int getCapacity() {
        return this.capacity;
    }

}
