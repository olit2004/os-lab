public class Lock{
    static int lock = 0;  
    static int item = -1;  
    static class Producer extends Thread {
        public void run() {
            for (int i = 0; i <= 5; i++) {
                
                while (lock == 1);

                lock = 1; 
                item = i;
                System.out.println("Produced item " + item);
                lock = 0; 
            }
        }
    }

    static class Consumer extends Thread {
        public void run() {
            for (int i = 0; i <= 5; i++) {
              
                while (lock == 1);

                lock = 1; 
                System.out.println("Consumed item " + item);
                lock = 0; 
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