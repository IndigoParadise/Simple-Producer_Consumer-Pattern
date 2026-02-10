//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        // create the key
        final MyKeyHolder keyHolder = new MyKeyHolder();
        MyRingBuffer buffer = new MyRingBuffer(100);
        MyProducer producer =  new MyProducer();
        MyConsumer consumer = new MyConsumer();
        Runnable  producerTask = () ->{
            for(int i = 0; i < 100; i++ ){
                try {
                    producer.produce(buffer);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        };
        Runnable consumerTask = () ->{
            for(int i = 0; i < 100; i++ ){
                try {
                    consumer.consume(buffer);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        };
        Thread producerThread = new Thread(producerTask);
        Thread consumerThread = new Thread(consumerTask);
        producerThread.start();
        consumerThread.start();

        producerThread.join();
        consumerThread.join();
        System.out.println("Counter should be 0 : "+ buffer.getSize());

    }
}