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
    //Liste oder Hashmap? Hashset?
    // 1 Liste die "Kuchen" nimmt. Polymoprh Kuchensorten, aber wie dann zugriff auf Werte?
    // Einügen dann geändert werden
    //Verkaufsobjekt oder Kuchen?
    List<KuchenImpl> kuchenliste = new ArrayList<>();
    Map<Integer, KuchenImpl> kuchenMap = new HashMap<>();


    int arrayCounter = 0;
    ArrayList<Integer> openIds = new ArrayList<>();

    //Einfügen
    public Integer einfuegen(Sorten sorte, Hersteller hersteller, Collection<Allergen> allergen,
                             int naehrwert, int haltbarkeit, double preis, Date inspektionsdatum,
                             String kremsorte, String obstsorte) {
        if( sorte == null || hersteller == null || allergen == null || naehrwert <= 0 || haltbarkeit <= 0 ||
            preis <= 0.0 || inspektionsdatum == null ){
            return null;
        }
        switch (sorte) {
            case Kremkuchen:
                if (kremsorte == null ||obstsorte == null) {
                    return null;
                }
                arrayCounter++;
                KuchenImpl kuchen = new KremkuchenImpl(kremsorte, hersteller, allergen, naehrwert, Duration.ofDays(haltbarkeit), BigDecimal.valueOf(preis), inspektionsdatum, arrayCounter);

                kuchenMap.put(arrayCounter, kuchen);
                kuchenliste.add(kuchen);
                return arrayCounter;

            case Obstkuchen:
                if (kremsorte == null ||obstsorte == null) {
                    return null;
                }
                arrayCounter++;
                KuchenImpl obstkuchen = new ObstkuchenImpl(obstsorte, hersteller, allergen, naehrwert, Duration.ofDays(haltbarkeit), BigDecimal.valueOf(preis), inspektionsdatum, arrayCounter);

                kuchenMap.put(arrayCounter, obstkuchen);
                kuchenliste.add(obstkuchen);
                return arrayCounter;

            case Obsttorte:
                if(kremsorte == null || obstsorte == null) {
                    return null;
                }
                arrayCounter++;
                KuchenImpl obsttorte = new ObsttorteImpl( obstsorte, kremsorte, hersteller, allergen, naehrwert, Duration.ofDays(haltbarkeit), BigDecimal.valueOf(preis), inspektionsdatum, arrayCounter);

                kuchenMap.put(arrayCounter, obsttorte);
                kuchenliste.add(obsttorte);
                return arrayCounter;

            default:
                return null;
        }

    }
    //Auflisten
    /*
    public KuchenImpl[] auflisten(){

        if(kuchenliste.isEmpty()) {
            return new KuchenImpl[0];
        }

        KuchenImpl[] allCakeList = new KuchenImpl[kuchenliste.size()];
        for (int i = 0; i < kuchenliste.size(); i++) {
            allCakeList[i] = kuchenliste.get(i);
        }

        return allCakeList;
    }

     */
    public KuchenImpl[] auflisten2(){

        if(kuchenMap.isEmpty()) {
            return new KuchenImpl[0];
        }

        KuchenImpl[] allCakeList = new KuchenImpl[kuchenMap.size()];
        int i = 0;
        for (KuchenImpl kuchen : kuchenMap.values()) {
            allCakeList[i] = kuchen;
            i++;
        }

        return allCakeList;
    }
/*
    public ArrayList<KuchenImpl> auflisten(Sorten sorten){
        ArrayList<KuchenImpl> specificCakeList = new ArrayList<>();

        switch (sorten) {
            case Sorten.Kremkuchen:
                for (KuchenImpl kuchen : kuchenliste) {
                    if (kuchen instanceof KremkuchenImpl) {
                        specificCakeList.add(kuchen);
                    }
                }
                return specificCakeList;
            case Sorten.Obstkuchen:
                for (KuchenImpl kuchen : kuchenliste) {
                    if (kuchen instanceof ObstkuchenImpl) {
                        specificCakeList.add(kuchen);
                    }
                }
                return specificCakeList;
            case Sorten.Obsttorte:
                for (KuchenImpl kuchen : kuchenliste) {
                    if (kuchen instanceof ObsttorteImpl) {

                        specificCakeList.add(kuchen);
                    }
                }
                return specificCakeList;
            default:
                return null;
        }
    }

 */
    public ArrayList<KuchenImpl> auflisten2(Sorten sorte) {
        ArrayList<KuchenImpl> result = new ArrayList<>();

        for (KuchenImpl kuchen : kuchenMap.values()) {
            switch (sorte) {
                case Kremkuchen -> {
                    if (kuchen instanceof KremkuchenImpl) result.add(kuchen);
                }
                case Obstkuchen -> {
                    if (kuchen instanceof ObstkuchenImpl) result.add(kuchen);
                }
                case Obsttorte -> {
                    if (kuchen instanceof ObsttorteImpl) result.add(kuchen);
                }
            }
        }

        return result;
    }


    //Bearbeiten (Inspektionsdatum)

    public boolean bearbeiten(int id, Date inspektionsdatum) {
        if (inspektionsdatum != null && id > 0 && kuchenMap.containsKey(id)) {
            KuchenImpl kuchen = kuchenMap.get(id);
            if (kuchen != null) {
                kuchen.setInspektionsdatum(inspektionsdatum);
                return true;
            }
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



    static void main() {
        List<KuchenImpl> kuchenliste = new ArrayList<>();
        List<KuchenImpl> kuchenliste2 = new ArrayList<>();
        Map<Integer, KuchenImpl> kuchenMap = new HashMap<>();
        HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
        Collection<Allergen> allergenen = new ArrayList<>();
        allergenen.add(Allergen.Erdnuss);
        int naehrwert = 100;
        Duration haltbarkeit = Duration.ofDays(7);
        BigDecimal preis = BigDecimal.valueOf(10.0);
        Date inspektionsdatum = new Date();
        int fachnummer = 1;
        String kremsorte = "Vanille";
        String obstsorte = "Erdbeere";

        KuchenImpl kuchen = new KremkuchenImpl(kremsorte,hersteller, allergenen, naehrwert, haltbarkeit,preis,inspektionsdatum,fachnummer);
        KremkuchenImpl kuchen2 = new KremkuchenImpl( kremsorte,hersteller, allergenen, naehrwert, haltbarkeit,preis,inspektionsdatum,fachnummer);
        kuchenliste.add(kuchen);
        kuchenliste2.add(kuchenliste.get(0));
        kuchenMap.put(3, kuchen);
        kuchenMap.put(4, kuchen2);

        for (KuchenImpl kucen : kuchenMap.values()) {
            System.out.println(kucen.getAllergene());

        }
    }
}
