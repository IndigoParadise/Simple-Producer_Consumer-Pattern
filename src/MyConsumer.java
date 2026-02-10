public class MyConsumer {

    public void consume(MyBuffer buffer, MyKeyHolder keyHolder){
        synchronized(keyHolder.getKey()) {
            if (buffer.isEmpty()) {
                try{
                    keyHolder.getKey().wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Consumed value:" + buffer.removeValue());
            keyHolder.getKey().notifyAll();
        }

    }

}
