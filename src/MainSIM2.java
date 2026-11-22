import domainLogic.Kuchenoperation;
import sim.Beobachter.CreateObserver;
import sim.Beobachter.DeleteObeserver;
import sim.Consumer;
import sim.Producer;

import java.util.Scanner;

public class MainSIM2 {
    static void main() {
        int n = 3;
        int capacity = 10;
        Kuchenoperation k = new Kuchenoperation(capacity);
        DeleteObeserver deleteObeserver = new DeleteObeserver(k);
        CreateObserver createObserver = new CreateObserver(k);
        k.attach(deleteObeserver);
        k.attach(createObserver);

        for (int i = 0; i < n; i++) {
            Thread p  = new Thread(new Producer(k));
            Thread c = new Thread(new Consumer(k));
            p.start();
            c.start();
        }



    }
}
