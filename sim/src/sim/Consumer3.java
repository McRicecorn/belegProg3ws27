package sim;

import domainLogic.KuchenImpl;
import domainLogic.Kuchenoperation;
import kuchen.Kuchen;

import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public class Consumer3 implements Runnable{
    private final Kuchenoperation k;
    private final Condition isEmpty  ;
    private final Condition isFull ;
    private final Lock lock;

    public Consumer3(Kuchenoperation k, Lock lock, Condition isEmpty, Condition isFull) {
        this.k = k;
        this.lock = lock;
        this.isEmpty = isEmpty;
        this.isFull = isFull;
    }

    @Override
    public void run(){
        while(!Thread.currentThread().isInterrupted()){
            lock.lock();
            try {
                while (k.isEmpty()){
                    isEmpty.await();
                }
                consumer3();
                isEmpty.signalAll();

            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            finally {
                lock.unlock();
            }
        }


    }

    public void consumer3(){
        KuchenImpl[] list = k.auflisten2();
        KuchenImpl oldest;
        if (list.length == 0){
            return;
        }
        if (list.length > 1) {
            oldest = list[0];
            for (KuchenImpl kuchen : list) {
                if (oldest.getInspektionsdatum().before(kuchen.getInspektionsdatum())) {
                    oldest = kuchen;
                }

            }
            boolean w = k.loeschen(oldest.getFachnummer());
            if(w){
                System.out.println("Kuchen gelöscht: " + oldest.getFachnummer());
            }


        }
    }
}
