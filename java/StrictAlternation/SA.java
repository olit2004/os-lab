
class SA {

    static int turn = 0;// turn 0 for producer and turn 1 for the consumer 
    static int item = 0; 

    static class Producer extends Thread {
        public void run() {
            for (int i = 1; i <= 5; i++) {

                while (turn != 0);

                item = i;
                System.out.println("Produced: " + item);

                turn = 1;
            }
        }
    }

    static class Consumer extends Thread {
        public void run() {
            for (int i = 1; i <= 5; i++) {

                while (turn != 1);

                System.out.println("Consumed: " + item);

                turn = 0;
            }
        }
    }

    public static void main(String[] args) {
        Producer p = new Producer();
        Consumer c = new Consumer();

        p.start();
        c.start();
    }
}