package sim;

import domainLogic.*;
import kuchen.Allergen;
import kuchen.Sorten;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;

public class Producer implements Runnable {
    private final Kuchenoperation k;
    static int counter = 0;
    int counter2 = 0;
    List<Sorten> sortenList = List.of(Sorten.values());
    List<String> namensliste = List.of("haha", "haha2", "haha3");
    List<Allergen> allergenList = List.of(Allergen.values());
    List<String> mainsorteList = List.of("Buche", "Vanille", "Schoko");

    Random random = new Random();
    public Producer(Kuchenoperation k){
        this.k = k;
        counter++;
        counter2 = counter;
    }


    @Override
    public void run() {
        for(String name : namensliste){
            k.createHersteller(name);
        }
        while(true){
            synchronized (this.k){
                if(k.isFull()){
                    System.out.println("Producer-"+ counter2+":Kuchenliste ist voll");
                }
                else{
                step(random);

                }
            }
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    void step(Random random){
        //3 Listen?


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
