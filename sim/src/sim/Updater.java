package sim;

import domainLogic.KuchenImpl;
import domainLogic.Kuchenoperation;
import java.util.Random;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public class Updater implements Runnable{
    final private Kuchenoperation k;
    private final Condition isEmpty  ;
    private final Condition isFull ;
    private final Lock lock;

    Random rand = new Random();
    public Updater(Kuchenoperation k, Lock lock, Condition isEmpty, Condition isFull) {
        this.k = k;
        this.lock = lock;
        this.isEmpty = isEmpty;
        this.isFull = isFull;
    }


    @Override
    public void run() {
        Random random = new Random();

        while (!Thread.currentThread().isInterrupted()) {

            lock.lock();

            try {
               updater();

            } finally {
                lock.unlock();
            }
        }
    }

    public void updater(){
        KuchenImpl[] list = k.auflisten2();
        if (list.length > 0){
            int i =list[rand.nextInt(list.length)].getFachnummer();
            boolean w = k.bearbeiten(i);
            if(w){
                System.out.println("Kuchen bearbeitet");
            }
        }
    }
}
