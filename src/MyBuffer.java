public class MyBuffer {
    private int[] buffer = new int[100];
    private int position = 0;
    public void addValue(int value){
        buffer[position++] = value;

    }
    public int removeValue(){

        return buffer[--position];
    }


    public boolean isEmpty(){
        return position == 0;
    }
    public boolean isFull(){
        return position == buffer.length;
    }
    public int getSize(){
        return position;
    }
}
