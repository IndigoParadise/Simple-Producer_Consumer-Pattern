//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        // create the key
        final MyKeyHolder keyHolder = new MyKeyHolder();
        MyBuffer buffer = new MyBuffer();
        MyProducer producer =  new MyProducer();
        MyConsumer consumer = new MyConsumer();
        Runnable  producerTask = () ->{
            for(int i = 0; i < 100; i++ ){
                producer.produce(buffer,keyHolder);
            }
        };
        Runnable consumerTask = () ->{
            for(int i = 0; i < 100; i++ ){
                consumer.consume(buffer,keyHolder);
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