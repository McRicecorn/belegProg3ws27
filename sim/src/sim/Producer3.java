package sim;

import domainLogic.*;
import kuchen.Allergen;
import kuchen.Sorten;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public class Producer3 implements Runnable {
    private final Kuchenoperation k;
    static int counter = 0;
    int counter2 = 0;
    private final Condition isEmpty  ;
    private final Condition isFull ;
    private final Lock lock;
    List<Sorten> sortenList = List.of(Sorten.values());
    List<String> namensliste = List.of("haha", "haha2", "haha3");
    List<Allergen> allergenList = List.of(Allergen.values());
    List<String> mainsorteList = List.of("Buche", "Vanille", "Schoko");

    Random random = new Random();
    public Producer3(Kuchenoperation k, Condition isEmpty, Condition isFull, Lock lock){
        this.k = k;
        counter++;
        counter2 = counter;
        this.lock = lock;
        this.isEmpty = isEmpty;
        this.isFull = isFull;
    }


    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()){
            lock.lock();

            try {
                for(String name : namensliste){
                k.createHersteller(name);
                }
                while(k.isFull()){
                    isFull.await();

                }

                step(random);
                Thread.sleep(1000);

                isFull.signalAll();
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            finally{
                lock.unlock();
            }
        }


    }

    void step(Random random){

        Sorten sorten = sortenList.get(random.nextInt(sortenList.size()));
        String name = namensliste.get(random.nextInt(namensliste.size()));
        BigDecimal preis = new BigDecimal(random.nextInt(100));
        int naehrwert = random.nextInt(100);
        Duration dauer = Duration.ofHours(random.nextInt(10));
        Set<Allergen> allergene= new HashSet<>();
        for (int i = 0; i < random.nextInt(allergenList.size()); i++) {
            allergene.add(allergenList.get(random.nextInt(allergenList.size())));

        }
        String mainsorte = mainsorteList.get(random.nextInt(mainsorteList.size())); //how to random?
        String extrasorte = sorten == Sorten.Obsttorte ? mainsorteList.get(random.nextInt(mainsorteList.size())) : null;


        System.out.println("Producer-"+ counter2+ " Versuche Kuchen einzufügen");
        k.einfuegen(sorten ,name, preis, naehrwert, dauer, allergene, mainsorte, extrasorte == null? null : extrasorte);
    }



}
