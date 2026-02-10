import java.util.concurrent.ThreadLocalRandom;

public class MyProducer {


    void produce(MyRingBuffer buffer) throws InterruptedException {
            buffer.put(generateRandomValue());
    }

    private int generateRandomValue(){
        return ThreadLocalRandom.current().nextInt(100);
    }

}
