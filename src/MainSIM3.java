import domainLogic.Kuchenoperation;
import sim.*;
import sim.Beobachter.CreateObserver;
import sim.Beobachter.DeleteObeserver;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MainSIM3 {

    private static final Lock lock=new ReentrantLock();
    private static final Condition isEmpty = lock.newCondition();
    private static final Condition isFull = lock.newCondition();
    static void main() {
        int n = 3;
        int capacity = 10;
        int milliSeconds = 5000;


        Kuchenoperation k = new Kuchenoperation(capacity);





        for (int i = 0; i < n; i++) {
            Thread p  = new Thread(new Producer3(k,isEmpty,isFull,lock));
            Thread c = new Thread(new Consumer3(k, lock,isEmpty,isFull));
            Thread u = new Thread(new Updater(k,lock,isEmpty,isFull));
            p.start();
            c.start();
            u.start();
        }
        Thread t = new Thread(new Status(k,milliSeconds));
        t.start();
    }
}
