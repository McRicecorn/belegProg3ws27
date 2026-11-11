package domainLogic;

import EventSystem.Subjekt;
import kuchen.Allergen;
import verwaltung.Hersteller;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;

public class Kuchenoperation extends Subjekt {


    //3Listen
    Map<Integer, Map<Sorten,KuchenImpl>> kuchenMap = new HashMap<>();
    HashMap<String, Hersteller> herstellerSet = new HashMap<>();
    int arrayCounter = 1;
    ArrayList<Integer> openIds = new ArrayList<>();

    int capacity = Integer.MAX_VALUE;

    public Kuchenoperation(){
    }
    public Kuchenoperation(int capacity){
        this.capacity = capacity;
    }

    //Einfügen
    //Statt spezifisch kremsorte obstsorte/ mainsorte extrasorte
    //optionale Werte = inspektionsdatum, Krem -& Obstsorte???
    public Integer einfuegen(Sorten sorte, String hersteller,BigDecimal preis,int naehrwert,Duration haltbarkeit, Collection<Allergen> allergen,
                             Date inspektionsdatum,
                             String mainsorte, String extrasorte) {
        if( capacity <= kuchenMap.size() || sorte == null || hersteller == null|| hersteller.isBlank() || !herstellerSet.containsKey(hersteller) || allergen == null || naehrwert <= 0 || haltbarkeit == null|| haltbarkeit.isNegative()|| haltbarkeit.isZero() ||
            preis == null||preis.compareTo(BigDecimal.ZERO) <= 0 || inspektionsdatum == null || mainsorte == null ){
            return null;
        }
        Hersteller hersteller1 = herstellerSet.get(hersteller);

        switch (sorte) {
            case Kremkuchen:


                int kuchenIdKrem;
                if(openIds.isEmpty()){
                    kuchenIdKrem = arrayCounter;
                    arrayCounter++;
                }
                else{
                    kuchenIdKrem = openIds.get(0);
                    openIds.remove(0);
                }
                KuchenImpl kuchen = new KremkuchenImpl(mainsorte, hersteller1, allergen, naehrwert, haltbarkeit, preis, inspektionsdatum, kuchenIdKrem);

                kuchenMap.put(kuchenIdKrem, Map.of(sorte,kuchen));

                notifyObservers();
                return kuchenIdKrem;

            case Obstkuchen:

                int kuchenIdObst;
                if(openIds.isEmpty()){
                    kuchenIdObst = arrayCounter;
                    arrayCounter++;
                }
                else{
                    kuchenIdObst = openIds.get(0);
                    openIds.remove(0);
                }
                KuchenImpl obstkuchen = new ObstkuchenImpl(mainsorte, hersteller1, allergen, naehrwert, haltbarkeit, preis, inspektionsdatum, kuchenIdObst);

                kuchenMap.put(kuchenIdObst,Map.of(sorte, obstkuchen));
                notifyObservers();
                return kuchenIdObst;

            case Obsttorte:
                if(extrasorte.isBlank()) {
                    return null;
                }
                int kuchenIdTorte;
                if(openIds.isEmpty()){
                    kuchenIdTorte = arrayCounter;
                    arrayCounter++;
                }
                else{
                    kuchenIdTorte = openIds.get(0);
                    openIds.remove(0);
                }
                KuchenImpl obsttorte = new ObsttorteImpl( extrasorte, mainsorte, hersteller1, allergen, naehrwert, haltbarkeit, preis, inspektionsdatum, kuchenIdTorte);

                kuchenMap.put(kuchenIdTorte, Map.of(sorte,obsttorte));
                notifyObservers();
                return kuchenIdTorte;

            default:
                return null;
        }

    }


    //Hersteller erstellen ->
    public boolean createHersteller(String herstellerName){
        if(herstellerSet.containsKey(herstellerName)|| herstellerName == null || herstellerName.isBlank())
            return false;
        Hersteller hersteller = new HerstellerImpl(herstellerName);
        herstellerSet.put(hersteller.getName(), hersteller);
        return true;
    }

    //READ
    //auflisten Hersteller nötig
    public KuchenImpl[] auflisten2() {
        KuchenImpl[] allCakeList = new KuchenImpl[kuchenMap.size()];
        int i = 0;

        for (Map<Sorten, KuchenImpl> cakeMap : kuchenMap.values()) {
            for (KuchenImpl kuchen : cakeMap.values()) {
                allCakeList[i] = kuchen;
                i++;
            }
        }

        return allCakeList;
    }

    public List<KuchenImpl> auflisten2(Sorten sorte) {
        if(sorte == null)
            return new ArrayList<>();
        final ArrayList<KuchenImpl> result = new ArrayList<>();

        for (Map<Sorten, KuchenImpl> cakeMap : kuchenMap.values()) {
            if (cakeMap.containsKey(sorte)) result.add(cakeMap.get(sorte));
        }

        return result;
    }

    public Hersteller[] auflistenHerstelller() {
        Hersteller[] hersteller = new Hersteller[herstellerSet.size()];
        int i = 0;
        for (Hersteller h : herstellerSet.values()) {
            hersteller[i] = h;
            i++;
        }

        return hersteller;
    }

    public Set<Allergen> auflistenAllergene(char c) {
        Set<Allergen> allergen = new HashSet<>();

        if (c == 'i') {
            for (Map<Sorten, KuchenImpl> cakeMap : kuchenMap.values()) {
                for (KuchenImpl k : cakeMap.values()) {
                    allergen.addAll(k.getAllergene());
                }
            }

        } else if (c == 'e') {
            allergen.addAll(Arrays.asList(Allergen.values()));

            for (Map<Sorten, KuchenImpl> cakeMap : kuchenMap.values()) {
                for (KuchenImpl k : cakeMap.values()) {
                    allergen.removeAll(k.getAllergene());
                }
            }
        }

        return allergen;
    }

    public int getCapacity(){
        return capacity;
    }


    //Bearbeiten (Inspektionsdatum)
    //Muss noch Kuchen ersetzen
    public boolean bearbeiten(int id, Date inspektionsdatum) {
        if (inspektionsdatum != null && id > 0 && kuchenMap.containsKey(id)) {
            KuchenImpl kuchen = kuchenMap.get(id).values().iterator().next();

            if (kuchen.getInspektionsdatum().before(inspektionsdatum)) {
                kuchen.setInspektionsdatum(inspektionsdatum);


                return true;
            }

        }

        return false;
    }

    //Löschen
    public boolean loeschen(int id) {
        if (id > 0 && kuchenMap.containsKey(id) && capacity > 0) {
            kuchenMap.remove(id);
            openIds.add(id);
            notifyObservers();
            return true;
        }
        return false;
    }

    public boolean loeschen(String hersteller) {

        if (hersteller == null || !herstellerSet.containsKey(hersteller) || capacity == 0) {
            return false;
        }

        for (Integer id : new ArrayList<>(kuchenMap.keySet())) {
            KuchenImpl k = kuchenMap.get(id).values().iterator().next();

            if (k.getHersteller().getName().equals(hersteller)) {
                kuchenMap.remove(id);
                openIds.add(id);
            }
        }

        herstellerSet.remove(hersteller);
        notifyObservers();
        return true;
    }

    //Hersteller löschen - verknüpfte Kuchen löschen
    static void main() {
        Sorten sorte = Sorten.Kremkuchen;
        boolean works = (sorte.equals(Sorten.valueOf("KREMKUCHEN")));
        System.out.println(works);
    }



}
