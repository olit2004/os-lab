package TSL;

class TSL {

    static boolean lock =false;
    static int item =0;


    static synchronized boolean testAndSet(){

        boolean old =lock ;
        lock=true;
        return old ;

    }

    static void releaseLock (){
        lock =false ;
    }


  static  class Producer extends Thread {
    public void run(){
    for (int i=0; i<=5 ;i++){

            while(testAndSet());
            item=i;
            System.out.println("produced item "+item);
            releaseLock();

    }


    }
  }

  static class Consumer extends  Thread {
    public void run (){
    for (int i=0; i<=5 ;i++){

            while(testAndSet());
         
            System.out.println("consumed item "+item);
            releaseLock();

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
