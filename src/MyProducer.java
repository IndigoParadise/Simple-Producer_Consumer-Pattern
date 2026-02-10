import java.util.concurrent.ThreadLocalRandom;

public class MyProducer {


    void produce(MyBuffer buffer,MyKeyHolder keyHolder) {
        synchronized (keyHolder.getKey()) {
            if(buffer.isFull()){
                try{
                    keyHolder.getKey().wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            buffer.addValue(generateRandomValue());
            keyHolder.getKey().notifyAll();
        }
    }

    private int generateRandomValue(){
        return ThreadLocalRandom.current().nextInt(100);
    }

}
