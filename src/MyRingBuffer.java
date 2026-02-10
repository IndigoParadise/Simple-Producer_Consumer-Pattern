public class MyRingBuffer {
    private final int[] buffer;
    private int size = 0;
    private int head = 0;
    private int tail = 0;

    public MyRingBuffer(int capacity){
        if(capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        buffer = new int[capacity];
    }
    public synchronized void  put(int value) throws InterruptedException {
        while(isFull()){
            wait();
        }
        buffer[tail] = value;
        tail = (tail + 1) % buffer.length;
        size++;
        notifyAll();
    }
    public synchronized int take() throws InterruptedException {
        while(isEmpty()){
            wait();
        }
        int value = buffer[head];
        head = (head+1)%buffer.length;
        size--;
        notifyAll();
        return value;
    }
    public int removeValueAt(int index){
        if(index >size) throw new IndexOutOfBoundsException("Index out of bounds");
        int lastValue = getLastValue(buffer);
        int removedValue = buffer[index];
        buffer[index] = lastValue;
        size--;
        return removedValue;
    }


    private boolean isEmpty(){
        return size == 0;
    }
    public boolean isFull(){
        return size == buffer.length;
    }
    public int getSize(){
        return size;
    }
    private int getLastValue(int[] buffer){
        return buffer[size-1];
    }
}
