import domainLogic.Kuchenoperation;

import sim.Consumer;
import sim.Producer;


public class MainSIM1 {
    static void main() {
        Kuchenoperation k = new Kuchenoperation();

        Thread p  = new Thread(new Producer(k));
        Thread c = new Thread(new Consumer(k));
        p.start();
        c.start();


    }

}
