package domainLogic;

import kuchen.Allergen;
import kuchen.Kuchen;
import verwaltung.Hersteller;
import verwaltung.Verkaufsobjekt;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;

public class Kuchenoperation {

    public enum Sorten {
        Kremkuchen,
        Obstkuchen,
        Obsttorte,
    }
    //3Listen
    Map<Integer, KuchenImpl> kuchenMap = new HashMap<>();
    int arrayCounter = 1;
    ArrayList<Integer> openIds = new ArrayList<>();

    //Einfügen
    public Integer einfuegen(Sorten sorte, Hersteller hersteller, Collection<Allergen> allergen,
                             int naehrwert, Duration haltbarkeit, BigDecimal preis, Date inspektionsdatum,
                             String kremsorte, String obstsorte) {
        if( sorte == null || hersteller == null || allergen == null || naehrwert <= 0 || haltbarkeit == null|| haltbarkeit.isNegative()|| haltbarkeit.isZero() ||
            preis.compareTo(BigDecimal.ZERO) <= 0 || inspektionsdatum == null ){
            return null;
        }
        switch (sorte) {
            case Kremkuchen:
                if (kremsorte == null ) {
                    return null;
                }

                int kuchenIdKrem;
                if(openIds.isEmpty()){
                    kuchenIdKrem = arrayCounter;
                    arrayCounter++;
                }
                else{
                    kuchenIdKrem = openIds.get(0);
                    openIds.remove(0);
                }
                KuchenImpl kuchen = new KremkuchenImpl(kremsorte, hersteller, allergen, naehrwert, haltbarkeit, preis, inspektionsdatum, kuchenIdKrem);

                kuchenMap.put(kuchenIdKrem, kuchen);

                return kuchenIdKrem;

            case Obstkuchen:
                if (obstsorte == null) {
                    return null;
                }
                int kuchenIdObst;
                if(openIds.isEmpty()){
                    kuchenIdObst = arrayCounter;
                    arrayCounter++;
                }
                else{
                    kuchenIdObst = openIds.get(0);
                    openIds.remove(0);
                }
                KuchenImpl obstkuchen = new ObstkuchenImpl(obstsorte, hersteller, allergen, naehrwert, haltbarkeit, preis, inspektionsdatum, kuchenIdObst);

                kuchenMap.put(kuchenIdObst, obstkuchen);
                return kuchenIdObst;

            case Obsttorte:
                if(kremsorte == null || obstsorte == null) {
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
                KuchenImpl obsttorte = new ObsttorteImpl( obstsorte, kremsorte, hersteller, allergen, naehrwert, haltbarkeit, preis, inspektionsdatum, kuchenIdTorte);

                kuchenMap.put(kuchenIdTorte, obsttorte);
                return kuchenIdTorte;

            default:
                return null;
        }

    }

    public KuchenImpl[] auflisten2(){



        KuchenImpl[] allCakeList = new KuchenImpl[kuchenMap.size()];
        int i = 0;
        for (KuchenImpl kuchen : kuchenMap.values()) {
            allCakeList[i] = kuchen;
            i++;
        }

        return allCakeList;
    }

    public ArrayList<KuchenImpl> auflisten2(Sorten sorte) {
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


    //Bearbeiten (Inspektionsdatum)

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




}
