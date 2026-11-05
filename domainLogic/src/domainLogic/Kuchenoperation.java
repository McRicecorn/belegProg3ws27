package domainLogic;

import kuchen.Allergen;
import kuchen.Kuchen;
import verwaltung.Hersteller;
import verwaltung.Verkaufsobjekt;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;

public class Kuchenoperation {


    //3Listen
    Map<Integer, KuchenImpl> kuchenMap = new HashMap<>();
    HashMap<String, Hersteller> herstellerSet = new HashMap<>();
    int arrayCounter = 1;
    ArrayList<Integer> openIds = new ArrayList<>();

    //Einfügen
    //Statt spezifisch kremsorte obstsorte/ mainsorte extrasorte
    //optionale Werte = inspektionsdatum, Krem -& Obstsorte???
    public Integer einfuegen(Sorten sorte, String hersteller,BigDecimal preis,Integer naehrwert,Duration haltbarkeit, Collection<Allergen> allergen,
                             Date inspektionsdatum,
                             String mainsorte, String extrasorte) {
        if( sorte == null || hersteller == null|| hersteller.isBlank() || !herstellerSet.containsKey(hersteller) || allergen == null || naehrwert <= 0 || haltbarkeit == null|| haltbarkeit.isNegative()|| haltbarkeit.isZero() ||
            preis.compareTo(BigDecimal.ZERO) <= 0 || inspektionsdatum == null || mainsorte == null){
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

                kuchenMap.put(kuchenIdKrem, kuchen);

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

                kuchenMap.put(kuchenIdObst, obstkuchen);
                return kuchenIdObst;

            case Obsttorte:
                if(extrasorte == null) {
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

                kuchenMap.put(kuchenIdTorte, obsttorte);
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
    public KuchenImpl[] auflisten2(){



        KuchenImpl[] allCakeList = new KuchenImpl[kuchenMap.size()];
        int i = 0;
        for (KuchenImpl kuchen : kuchenMap.values()) {
            allCakeList[i] = kuchen;
            i++;
        }

        return allCakeList;
    }

    public List<KuchenImpl> auflisten2(Sorten sorte) {
        if(sorte == null)
            return null;
        ArrayList<KuchenImpl> result = new ArrayList<>();

        for (KuchenImpl cake : kuchenMap.values()) {
            switch (sorte) {
                case Kremkuchen -> {
                    if (cake instanceof KremkuchenImpl) result.add(cake);
                }
                case Obstkuchen -> {
                    if (cake instanceof ObstkuchenImpl) result.add(cake);
                }
                case Obsttorte -> {
                    if (cake instanceof ObsttorteImpl) result.add(cake);
                }
            }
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

    //Bearbeiten (Inspektionsdatum)
    //Muss noch Kuchen ersetzen
    public boolean bearbeiten(int id, Date inspektionsdatum) {
        if (inspektionsdatum != null && id > 0 && kuchenMap.containsKey(id)) {
            KuchenImpl kuchen = kuchenMap.get(id);

                kuchen.setInspektionsdatum(inspektionsdatum);

                return true;

        }

        return false;
    }

    //Löschen
    public boolean loeschen(int id) {
        if (id > 0 && kuchenMap.containsKey(id)) {
            kuchenMap.remove(id);
            openIds.add(id);
            return true;
        }
        return false;
    }

    //Hersteller löschen - verknüpfte Kuchen löschen
    static void main() {
        Sorten sorte = Sorten.Kremkuchen;
        boolean works = (sorte.equals("KREMKUCHEN"));
        System.out.println(works);
    }



}
