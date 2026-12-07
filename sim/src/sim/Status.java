package sim;

import domainLogic.KuchenImpl;
import domainLogic.Kuchenoperation;

public class Status implements Runnable{
    final private Kuchenoperation k;
    private int millis;
    public Status(Kuchenoperation k, int millis) {
        this.k = k;
        this.millis = millis;
    }


    @Override
    public void run() {
       while (!Thread.currentThread().isInterrupted()) {
           status();
           try {
               Thread.sleep(millis);
           }
           catch (InterruptedException e) {
               e.printStackTrace();
           }
       }
    }

    public void status(){
        KuchenImpl[] list2 = k.auflisten2();
        System.out.println("Derzeitige Anzahl an Kuchen: " + list2.length);
        for (KuchenImpl kuchen : list2) {
            System.out.println("Kuchen: " + kuchen.getFachnummer());
        }
    }

}
