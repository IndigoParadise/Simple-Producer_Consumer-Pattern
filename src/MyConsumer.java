public class MyConsumer {

    public int consume(MyRingBuffer buffer) throws InterruptedException {
            return buffer.take();
    }

}


