package sim;

import domainLogic.KuchenImpl;
import domainLogic.Kuchenoperation;
import java.util.Random;

public class Consumer implements Runnable{
    private final Kuchenoperation k;
    Random rand = new Random();
    static int counter = 0;
    int counter2 = 0;
    public Consumer(Kuchenoperation k){
        this.k = k;
        counter++;
        counter2 = counter;
    }

    @Override
    public void run(){
        while(true){
            synchronized (this.k){
                    konsumer();
            }
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    void konsumer(){
        KuchenImpl[] kuchenList = k.auflisten2() ;
        System.out.println("Consumer-"+ counter2+":Kuchenliste wurde abgerufen");

        int i;
        if(kuchenList.length > 0){
            i = kuchenList[rand.nextInt(kuchenList.length)].getFachnummer();
            k.loeschen(i);



    }

}}
